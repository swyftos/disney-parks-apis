package com.onetrust.otpublishers.headless.UI.DataModels;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.onetrust.otpublishers.headless.UI.DataModels.l[], still in use, count: 1, list:
  (r0v1 com.onetrust.otpublishers.headless.UI.DataModels.l[]) from 0x002e: INVOKE (r0v1 com.onetrust.otpublishers.headless.UI.DataModels.l[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries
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
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class l {
    Grant,
    Deny,
    NoToggle,
    AlwaysActive;


    @NotNull
    public static final a a;

    public static final class a {
    }

    static {
        EnumEntriesKt.enumEntries(lVarArr);
        a = new a();
    }

    public l() {
        super(str, i);
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f.clone();
    }
}
