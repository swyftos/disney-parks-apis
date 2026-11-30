package com.adobe.marketing.mobile.services;

import com.adobe.marketing.mobile.MobilePrivacyStatus;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public abstract class HitQueuing {
    public abstract void beginProcessing();

    public abstract void clear();

    public abstract void close();

    public abstract int count();

    public abstract boolean queue(DataEntity dataEntity);

    public abstract void suspend();

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.services.HitQueuing$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$adobe$marketing$mobile$MobilePrivacyStatus;

        static {
            int[] iArr = new int[MobilePrivacyStatus.values().length];
            $SwitchMap$com$adobe$marketing$mobile$MobilePrivacyStatus = iArr;
            try {
                iArr[MobilePrivacyStatus.OPT_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$MobilePrivacyStatus[MobilePrivacyStatus.OPT_OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public void handlePrivacyChange(MobilePrivacyStatus mobilePrivacyStatus) {
        int i = AnonymousClass1.$SwitchMap$com$adobe$marketing$mobile$MobilePrivacyStatus[mobilePrivacyStatus.ordinal()];
        if (i == 1) {
            beginProcessing();
        } else if (i == 2) {
            suspend();
            clear();
        } else {
            suspend();
        }
    }
}
