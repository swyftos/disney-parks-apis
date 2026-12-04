package p032kotlin.reflect.jvm.internal.impl.resolve.scopes;

import Ka.l;
import java.util.Collection;
import java.util.Set;
import p032kotlin.collections.U;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import p032kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import p032kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public interface MemberScope extends ResolutionScope {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final l<Name, Boolean> ALL_NAME_FILTER = new l() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope$Companion$$Lambda$0
            @Override // Ka.l
            public Object invoke(Object obj) {
                return Boolean.valueOf(MemberScope.Companion.ALL_NAME_FILTER$lambda$0((Name) obj));
            }
        };

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean ALL_NAME_FILTER$lambda$0(Name it) {
            C1346t.f(it, "it");
            return true;
        }

        public final l<Name, Boolean> getALL_NAME_FILTER() {
            return ALL_NAME_FILTER;
        }
    }

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class DefaultImpls {
        public static void recordLookup(MemberScope memberScope, Name name, LookupLocation location) {
            C1346t.f(name, "name");
            C1346t.f(location, "location");
            ResolutionScope.DefaultImpls.recordLookup(memberScope, name, location);
        }
    }

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class Empty extends MemberScopeImpl {
        public static final Empty INSTANCE = new Empty();

        private Empty() {
        }

        @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        public Set<Name> getClassifierNames() {
            return U.d();
        }

        @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        public Set<Name> getFunctionNames() {
            return U.d();
        }

        @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        public Set<Name> getVariableNames() {
            return U.d();
        }
    }

    Set<Name> getClassifierNames();

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    Collection<? extends SimpleFunctionDescriptor> getContributedFunctions(Name name, LookupLocation lookupLocation);

    Collection<? extends PropertyDescriptor> getContributedVariables(Name name, LookupLocation lookupLocation);

    Set<Name> getFunctionNames();

    Set<Name> getVariableNames();
}
