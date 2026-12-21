package A7;

import L7.ClientAnalyticsEvent;
import L7.ClientAnalyticsScreen;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: A7.b, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ClientAnalyticsForm.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u001cR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010\u001cR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010\u0010\"\u0004\b(\u0010\u001cR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0019\u001a\u0004\b6\u0010\u0010\"\u0004\b7\u0010\u001c¨\u00068"}, d2 = {"LA7/b;", "", "", "advertisingId", "deviceId", "cid", "latitude", "longitude", "LL7/h;", "screen", "LL7/g;", "event", "deviceDateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LL7/h;LL7/g;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getAdvertisingId", "setAdvertisingId", "(Ljava/lang/String;)V", "b", "getDeviceId", "setDeviceId", "c", "getCid", "setCid", "d", "getLatitude", "setLatitude", "e", "getLongitude", "setLongitude", "f", "LL7/h;", "getScreen", "()LL7/h;", "setScreen", "(LL7/h;)V", "g", "LL7/g;", "getEvent", "()LL7/g;", "setEvent", "(LL7/g;)V", "h", "getDeviceDateTime", "setDeviceDateTime", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ClientAnalyticsForm {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("advertisingId")
    private String advertisingId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("deviceId")
    private String deviceId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("cid")
    private String cid;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("latitude")
    private String latitude;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("longitude")
    private String longitude;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("screen")
    private ClientAnalyticsScreen screen;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("event")
    private ClientAnalyticsEvent event;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("deviceDateTime")
    private String deviceDateTime;

    public ClientAnalyticsForm() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientAnalyticsForm)) {
            return false;
        }
        ClientAnalyticsForm clientAnalyticsForm = (ClientAnalyticsForm) other;
        return C4448t.a(this.advertisingId, clientAnalyticsForm.advertisingId) && C4448t.a(this.deviceId, clientAnalyticsForm.deviceId) && C4448t.a(this.cid, clientAnalyticsForm.cid) && C4448t.a(this.latitude, clientAnalyticsForm.latitude) && C4448t.a(this.longitude, clientAnalyticsForm.longitude) && C4448t.a(this.screen, clientAnalyticsForm.screen) && C4448t.a(this.event, clientAnalyticsForm.event) && C4448t.a(this.deviceDateTime, clientAnalyticsForm.deviceDateTime);
    }

    public int hashCode() {
        String str = this.advertisingId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deviceId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cid;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.latitude;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.longitude;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ClientAnalyticsScreen clientAnalyticsScreen = this.screen;
        int iHashCode6 = (iHashCode5 + (clientAnalyticsScreen == null ? 0 : clientAnalyticsScreen.hashCode())) * 31;
        ClientAnalyticsEvent clientAnalyticsEvent = this.event;
        return ((iHashCode6 + (clientAnalyticsEvent != null ? clientAnalyticsEvent.hashCode() : 0)) * 31) + this.deviceDateTime.hashCode();
    }

    public String toString() {
        return "ClientAnalyticsForm(advertisingId=" + this.advertisingId + ", deviceId=" + this.deviceId + ", cid=" + this.cid + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", screen=" + this.screen + ", event=" + this.event + ", deviceDateTime=" + this.deviceDateTime + ")";
    }

    public ClientAnalyticsForm(String str, String str2, String str3, String str4, String str5, ClientAnalyticsScreen clientAnalyticsScreen, ClientAnalyticsEvent clientAnalyticsEvent, String deviceDateTime) {
        C4448t.f(deviceDateTime, "deviceDateTime");
        this.advertisingId = str;
        this.deviceId = str2;
        this.cid = str3;
        this.latitude = str4;
        this.longitude = str5;
        this.screen = clientAnalyticsScreen;
        this.event = clientAnalyticsEvent;
        this.deviceDateTime = deviceDateTime;
    }

    public /* synthetic */ ClientAnalyticsForm(String str, String str2, String str3, String str4, String str5, ClientAnalyticsScreen clientAnalyticsScreen, ClientAnalyticsEvent clientAnalyticsEvent, String str6, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : clientAnalyticsScreen, (i10 & 64) != 0 ? null : clientAnalyticsEvent, (i10 & 128) != 0 ? "" : str6);
    }
}
