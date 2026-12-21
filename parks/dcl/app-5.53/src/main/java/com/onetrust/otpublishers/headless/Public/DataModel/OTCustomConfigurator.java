package com.onetrust.otpublishers.headless.Public.DataModel;

import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/onetrust/otpublishers/headless/Public/DataModel/OTCustomConfigurator;", "", "<init>", "()V", "Companion", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OTCustomConfigurator {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static OTCustomConfigurator c;
    public OTProxyManager a;
    public ProfileAgeRangeInterface b;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0007J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/onetrust/otpublishers/headless/Public/DataModel/OTCustomConfigurator$Companion;", "", "()V", "privateSharedInstance", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTCustomConfigurator;", "sharedInstance", "getSharedInstance$annotations", "getSharedInstance", "()Lcom/onetrust/otpublishers/headless/Public/DataModel/OTCustomConfigurator;", "getProfileAgeRangeManager", "Lcom/onetrust/otpublishers/headless/Public/DataModel/ProfileAgeRangeInterface;", "getProxyDomainURLString", "", "proxyType", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTProxyType;", "setupProfileAgeRangeManager", "", "provider", "setupProxyManager", "manager", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTProxyManager;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getSharedInstance$annotations() {
        }

        @JvmStatic
        public final ProfileAgeRangeInterface getProfileAgeRangeManager() {
            OTCustomConfigurator oTCustomConfigurator = OTCustomConfigurator.c;
            if (oTCustomConfigurator != null) {
                return oTCustomConfigurator.b;
            }
            return null;
        }

        public final OTCustomConfigurator getSharedInstance() {
            if (OTCustomConfigurator.c == null) {
                OTCustomConfigurator.c = new OTCustomConfigurator(null);
            }
            return OTCustomConfigurator.c;
        }

        @JvmStatic
        public final void setupProfileAgeRangeManager(ProfileAgeRangeInterface provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            if (OTCustomConfigurator.c == null) {
                OTCustomConfigurator.c = new OTCustomConfigurator(null);
            }
            OTCustomConfigurator oTCustomConfigurator = OTCustomConfigurator.c;
            if (oTCustomConfigurator == null) {
                return;
            }
            oTCustomConfigurator.b = provider;
        }

        @JvmStatic
        public final void setupProxyManager(OTProxyManager manager) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            if (OTCustomConfigurator.c == null) {
                OTCustomConfigurator.c = new OTCustomConfigurator(null);
            }
            OTCustomConfigurator oTCustomConfigurator = OTCustomConfigurator.c;
            if (oTCustomConfigurator == null) {
                return;
            }
            oTCustomConfigurator.a = manager;
        }

        private Companion() {
        }

        @JvmStatic
        public final String getProxyDomainURLString(OTProxyType proxyType) {
            Intrinsics.checkNotNullParameter(proxyType, "proxyType");
            if (OTCustomConfigurator.c == null) {
                return "";
            }
            OTCustomConfigurator oTCustomConfigurator = OTCustomConfigurator.c;
            Intrinsics.checkNotNull(oTCustomConfigurator);
            return OTCustomConfigurator.access$getProxyDomainURL(oTCustomConfigurator, proxyType);
        }
    }

    public /* synthetic */ OTCustomConfigurator(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmStatic
    public static final ProfileAgeRangeInterface getProfileAgeRangeManager() {
        return INSTANCE.getProfileAgeRangeManager();
    }

    @JvmStatic
    public static final String getProxyDomainURLString(OTProxyType oTProxyType) {
        return INSTANCE.getProxyDomainURLString(oTProxyType);
    }

    public static final OTCustomConfigurator getSharedInstance() {
        return INSTANCE.getSharedInstance();
    }

    @JvmStatic
    public static final void setupProfileAgeRangeManager(ProfileAgeRangeInterface profileAgeRangeInterface) {
        INSTANCE.setupProfileAgeRangeManager(profileAgeRangeInterface);
    }

    @JvmStatic
    public static final void setupProxyManager(OTProxyManager oTProxyManager) {
        INSTANCE.setupProxyManager(oTProxyManager);
    }

    private OTCustomConfigurator() {
    }

    public static final String access$getProxyDomainURL(OTCustomConfigurator oTCustomConfigurator, OTProxyType oTProxyType) {
        OTProxyManager oTProxyManager = oTCustomConfigurator.a;
        URL proxyDomain = oTProxyManager != null ? oTProxyManager.getProxyDomain(oTProxyType) : null;
        if (proxyDomain == null) {
            return "";
        }
        String string = proxyDomain.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string.length() == 0 ? "" : string;
    }
}
