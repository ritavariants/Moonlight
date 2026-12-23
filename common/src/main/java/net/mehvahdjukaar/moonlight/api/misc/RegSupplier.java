package net.mehvahdjukaar.moonlight.api.misc;

import com.mojang.datafixers.util.Either;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderOwner;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;

import java.util.Optional;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

/**
 * Basically a registry object wrapper and simple supplier with id and holder functionality for fabric
 * Supplier of a builtin registry. for the others use HolderRef or OptHolderRef
 */
// Holder is sealed in 26.2 so we can't implement it directly anymore, but we keep the same methods
public interface RegSupplier<T> extends Supplier<T> {

    @Override
    T get();

    Identifier getId();

    ResourceKey<T> getKey();

    default boolean is(T other) {
        return this.get() == other;
    }

    Holder<T> asHolder();

    default T value() {
        return get();
    }

    default boolean isBound() {
        return true;
    }

    default boolean areComponentsBound() {
        return true;
    }

    default boolean is(Identifier key) {
        return getId().equals(key);
    }

    default boolean is(ResourceKey<T> key) {
        return getKey() == key;
    }

    default boolean is(Predicate<ResourceKey<T>> predicate) {
        return predicate.test(getKey());
    }

    default boolean is(TagKey<T> tag) {
        return asHolder().is(tag);
    }

    @Deprecated
    default boolean is(Holder<T> holder) {
        return asHolder().is(holder);
    }

    default Stream<TagKey<T>> tags() {
        return asHolder().tags();
    }

    default DataComponentMap components() {
        return asHolder().components();
    }

    default Either<ResourceKey<T>, T> unwrap() {
        return asHolder().unwrap();
    }

    default Optional<ResourceKey<T>> unwrapKey() {
        return Optional.ofNullable(getKey());
    }

    default Holder.Kind kind() {
        return Holder.Kind.REFERENCE;
    }

    default boolean canSerializeIn(HolderOwner<T> registry) {
        return asHolder().canSerializeIn(registry);
    }

    default String getRegisteredName() {
        return this.unwrapKey().map(key -> key.identifier().toString()).orElse("[unregistered]");
    }
}
