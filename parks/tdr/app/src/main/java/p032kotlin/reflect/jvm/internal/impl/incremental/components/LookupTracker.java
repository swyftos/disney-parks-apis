package p032kotlin.reflect.jvm.internal.impl.incremental.components;

import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: LookupTracker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public interface LookupTracker {

    /* JADX INFO: compiled from: LookupTracker.kt */
    public static final class DO_NOTHING implements LookupTracker {
        public static final DO_NOTHING INSTANCE = new DO_NOTHING();

        private DO_NOTHING() {
        }

        @Override // p032kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker
        public boolean getRequiresPosition() {
            return false;
        }

        @Override // p032kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker
        public void record(String filePath, Position position, String scopeFqName, ScopeKind scopeKind, String name) {
            C1346t.f(filePath, "filePath");
            C1346t.f(position, "position");
            C1346t.f(scopeFqName, "scopeFqName");
            C1346t.f(scopeKind, "scopeKind");
            C1346t.f(name, "name");
        }
    }

    boolean getRequiresPosition();

    void record(String str, Position position, String str2, ScopeKind scopeKind, String str3);
}
