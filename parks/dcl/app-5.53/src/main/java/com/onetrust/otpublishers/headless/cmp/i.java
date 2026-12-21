package com.onetrust.otpublishers.headless.cmp;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v18 com.onetrust.otpublishers.headless.cmp.i[], still in use, count: 1, list:
  (r0v18 com.onetrust.otpublishers.headless.cmp.i[]) from 0x00b2: INVOKE (r0v18 com.onetrust.otpublishers.headless.cmp.i[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class i {
    /* JADX INFO: Fake field, exist only in values array */
    BANNER_ALLOW_ALL,
    /* JADX INFO: Fake field, exist only in values array */
    BANNER_REJECT_ALL,
    /* JADX INFO: Fake field, exist only in values array */
    BANNER_CLOSE,
    /* JADX INFO: Fake field, exist only in values array */
    BANNER_CONTINUE_WITHOUT_ACCEPTING,
    /* JADX INFO: Fake field, exist only in values array */
    PREFERENCE_CENTER_ALLOW_ALL,
    /* JADX INFO: Fake field, exist only in values array */
    PREFERENCE_CENTER_REJECT_ALL,
    /* JADX INFO: Fake field, exist only in values array */
    PREFERENCE_CENTER_CONFIRM,
    /* JADX INFO: Fake field, exist only in values array */
    PREFERENCE_CENTER_CLOSE,
    /* JADX INFO: Fake field, exist only in values array */
    VENDOR_LIST_ALLOW_ALL,
    /* JADX INFO: Fake field, exist only in values array */
    VENDOR_LIST_REJECT_ALL,
    /* JADX INFO: Fake field, exist only in values array */
    VENDOR_LIST_CONFIRM,
    /* JADX INFO: Fake field, exist only in values array */
    SDK_LIST_ALLOW_ALL,
    /* JADX INFO: Fake field, exist only in values array */
    SDK_LIST_REJECT_ALL,
    /* JADX INFO: Fake field, exist only in values array */
    SDK_LIST_CONFIRM,
    /* JADX INFO: Fake field, exist only in values array */
    GOOGLE_ADS_CONFIRM,
    /* JADX INFO: Fake field, exist only in values array */
    GOOGLE_ADS_OPTOUT,
    /* JADX INFO: Fake field, exist only in values array */
    SYNC_PROFILE,
    /* JADX INFO: Fake field, exist only in values array */
    AGEGATE_RANGE;

    static {
        EnumEntriesKt.enumEntries(iVarArr);
    }

    public i() {
        super(str, i);
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) a.clone();
    }
}
