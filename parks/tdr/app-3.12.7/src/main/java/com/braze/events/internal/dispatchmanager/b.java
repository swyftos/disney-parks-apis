package com.braze.events.internal.dispatchmanager;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.braze.events.internal.dispatchmanager.b[], still in use, count: 1, list:
  (r0v1 com.braze.events.internal.dispatchmanager.b[]) from 0x002e: INVOKE (r0v1 com.braze.events.internal.dispatchmanager.b[]) STATIC call: Ea.b.a(java.lang.Enum[]):Ea.a A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):Ea.a<E extends java.lang.Enum<E>> (m)] (LINE:47)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b {
    ADD_PENDING_BRAZE_EVENT,
    ADD_BRAZE_EVENTS,
    FLUSH_PENDING_BRAZE_EVENTS,
    ADD_REQUEST;

    static {
        Ea.b.a(bVarArr);
    }

    public b() {
        super(str, i);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f23934e.clone();
    }
}
