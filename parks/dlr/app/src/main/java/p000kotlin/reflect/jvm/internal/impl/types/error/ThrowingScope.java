package p000kotlin.reflect.jvm.internal.impl.types.error;

import com.disney.wdpro.dash.dao.f0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ThrowingScope extends ErrorScope {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThrowingScope(@NotNull ErrorScopeKind errorScopeKind, @NotNull String... strArr) {
        super(errorScopeKind, (String[]) Arrays.copyOf(strArr, strArr.length));
        Intrinsics.checkNotNullParameter(errorScopeKind, "kind");
        Intrinsics.checkNotNullParameter(strArr, "formatParams");
    }

    @Override // p000kotlin.reflect.jvm.internal.impl.types.error.ErrorScope
    @NotNull
    public Set<Name> getClassifierNames() {
        throw new IllegalStateException();
    }

    @Override // p000kotlin.reflect.jvm.internal.impl.types.error.ErrorScope
    @NotNull
    public ClassifierDescriptor getContributedClassifier(@NotNull Name name, @NotNull LookupLocation lookupLocation) {
        Intrinsics.checkNotNullParameter(name, f0.NAME_PROPERTY);
        Intrinsics.checkNotNullParameter(lookupLocation, "location");
        throw new IllegalStateException(getDebugMessage() + ", required name: " + name);
    }

    @Override // p000kotlin.reflect.jvm.internal.impl.types.error.ErrorScope
    @NotNull
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull DescriptorKindFilter descriptorKindFilter, @NotNull Function1<? super Name, Boolean> function1) {
        Intrinsics.checkNotNullParameter(descriptorKindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(function1, "nameFilter");
        throw new IllegalStateException(getDebugMessage());
    }

    @Override // p000kotlin.reflect.jvm.internal.impl.types.error.ErrorScope
    @NotNull
    public Set<Name> getFunctionNames() {
        throw new IllegalStateException();
    }

    @Override // p000kotlin.reflect.jvm.internal.impl.types.error.ErrorScope
    @NotNull
    public Set<Name> getVariableNames() {
        throw new IllegalStateException();
    }

    @Override // p000kotlin.reflect.jvm.internal.impl.types.error.ErrorScope
    @NotNull
    public String toString() {
        return "ThrowingScope{" + getDebugMessage() + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // p000kotlin.reflect.jvm.internal.impl.types.error.ErrorScope
    @NotNull
    public Set<SimpleFunctionDescriptor> getContributedFunctions(@NotNull Name name, @NotNull LookupLocation lookupLocation) {
        Intrinsics.checkNotNullParameter(name, f0.NAME_PROPERTY);
        Intrinsics.checkNotNullParameter(lookupLocation, "location");
        throw new IllegalStateException(getDebugMessage() + ", required name: " + name);
    }

    @Override // p000kotlin.reflect.jvm.internal.impl.types.error.ErrorScope
    @NotNull
    public Set<PropertyDescriptor> getContributedVariables(@NotNull Name name, @NotNull LookupLocation lookupLocation) {
        Intrinsics.checkNotNullParameter(name, f0.NAME_PROPERTY);
        Intrinsics.checkNotNullParameter(lookupLocation, "location");
        throw new IllegalStateException(getDebugMessage() + ", required name: " + name);
    }

    @Override // p000kotlin.reflect.jvm.internal.impl.types.error.ErrorScope
    @NotNull
    /* JADX INFO: renamed from: recordLookup, reason: merged with bridge method [inline-methods] */
    public Void mo681recordLookup(@NotNull Name name, @NotNull LookupLocation lookupLocation) {
        Intrinsics.checkNotNullParameter(name, f0.NAME_PROPERTY);
        Intrinsics.checkNotNullParameter(lookupLocation, "location");
        throw new IllegalStateException();
    }
}
