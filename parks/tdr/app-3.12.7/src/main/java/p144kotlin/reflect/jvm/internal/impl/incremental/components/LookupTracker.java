package p144kotlin.reflect.jvm.internal.impl.incremental.components;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: LookupTracker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public interface LookupTracker {

    /* JADX INFO: compiled from: LookupTracker.kt */
    public static final class DO_NOTHING implements LookupTracker {
        public static final DO_NOTHING INSTANCE = new DO_NOTHING();

        private DO_NOTHING() {
        }

        @Override // p144kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker
        public boolean getRequiresPosition() {
            return false;
        }

        @Override // p144kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker
        public void record(String filePath, Position position, String scopeFqName, ScopeKind scopeKind, String name) {
            C4448t.f(filePath, "filePath");
            C4448t.f(position, "position");
            C4448t.f(scopeFqName, "scopeFqName");
            C4448t.f(scopeKind, "scopeKind");
            C4448t.f(name, "name");
        }
    }

    boolean getRequiresPosition();

    void record(String str, Position position, String str2, ScopeKind scopeKind, String str3);
}
