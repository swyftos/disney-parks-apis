package com.disney.wdpro.park.onetrust;

import com.onetrust.otpublishers.headless.Public.OTEventListener;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u0019\u0010\u0018\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ!\u0010!\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\u001dJ!\u0010\"\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\"\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#¨\u0006%"}, d2 = {"Lcom/disney/wdpro/park/onetrust/d;", "Lcom/onetrust/otpublishers/headless/Public/OTEventListener;", "Lcom/disney/wdpro/park/onetrust/d$a;", "listener", "<init>", "(Lcom/disney/wdpro/park/onetrust/d$a;)V", "Lcom/onetrust/otpublishers/headless/Public/OTUIDisplayReason/OTUIDisplayReason;", "p0", "", "onShowBanner", "(Lcom/onetrust/otpublishers/headless/Public/OTUIDisplayReason/OTUIDisplayReason;)V", "onHideBanner", "()V", "onBannerClickedAcceptAll", "onBannerClickedRejectAll", "onShowPreferenceCenter", "onHidePreferenceCenter", "onPreferenceCenterAcceptAll", "onPreferenceCenterRejectAll", "onPreferenceCenterConfirmChoices", "onShowVendorList", "onHideVendorList", "onVendorConfirmChoices", "", "allSDKViewsDismissed", "(Ljava/lang/String;)V", "", "p1", "onVendorListVendorConsentChanged", "(Ljava/lang/String;I)V", "onVendorListVendorLegitimateInterestChanged", "purposeId", "consentStatus", "onPreferenceCenterPurposeConsentChanged", "onPreferenceCenterPurposeLegitimateInterestChanged", "Lcom/disney/wdpro/park/onetrust/d$a;", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d extends OTEventListener {
    public static final int $stable = 8;

    @NotNull
    private final a listener;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J!\u0010\n\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0004¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/park/onetrust/d$a;", "", "", "b", "()V", "a", "", "purposeId", "", "consentStatus", "c", "(Ljava/lang/String;I)V", "d", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a();

        void b();

        void c(@Nullable String purposeId, int consentStatus);

        void d();
    }

    public d(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.listener = aVar;
    }

    public void allSDKViewsDismissed(@Nullable String p0) {
    }

    public void onBannerClickedAcceptAll() {
    }

    public void onBannerClickedRejectAll() {
    }

    public void onHideBanner() {
    }

    public void onHidePreferenceCenter() {
        this.listener.a();
    }

    public void onHideVendorList() {
    }

    public void onPreferenceCenterAcceptAll() {
    }

    public void onPreferenceCenterConfirmChoices() {
        this.listener.d();
    }

    public void onPreferenceCenterPurposeConsentChanged(@Nullable String purposeId, int consentStatus) {
        this.listener.c(purposeId, consentStatus);
    }

    public void onPreferenceCenterPurposeLegitimateInterestChanged(@Nullable String p0, int p1) {
    }

    public void onPreferenceCenterRejectAll() {
    }

    public void onShowBanner(@Nullable OTUIDisplayReason p0) {
    }

    public void onShowPreferenceCenter(@Nullable OTUIDisplayReason p0) {
        this.listener.b();
    }

    public void onShowVendorList() {
    }

    public void onVendorConfirmChoices() {
    }

    public void onVendorListVendorConsentChanged(@Nullable String p0, int p1) {
    }

    public void onVendorListVendorLegitimateInterestChanged(@Nullable String p0, int p1) {
    }
}
