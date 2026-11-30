package com.disney.wdpro.facility.localization;

import com.looksery.sdk.touch.Gestures;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bñ\u0001\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\t\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\n\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0019\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u001a\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u001b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u001c\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u001d\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u001e\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u001f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010 \u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010!\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u0085\u0002\u0010\"\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0004HÖ\u0001R#\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0005\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R#\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R#\u0010\u0007\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R#\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R#\u0010\t\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R#\u0010\n\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R#\u0010\u000b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R#\u0010\f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006)"}, d2 = {"Lcom/disney/wdpro/facility/localization/StringsTextModel;", "", "childAuth", "", "", "fingerprint", "fnf1", "fnf2", "pin", "profile1", "profile2", "profileGlueText", "qr", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getChildAuth", "()Ljava/util/Map;", "getFingerprint", "getFnf1", "getFnf2", "getPin", "getProfile1", "getProfile2", "getProfileGlueText", "getQr", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class StringsTextModel {

    @Nullable
    private final Map<String, String> childAuth;

    @Nullable
    private final Map<String, String> fingerprint;

    @Nullable
    private final Map<String, String> fnf1;

    @Nullable
    private final Map<String, String> fnf2;

    @Nullable
    private final Map<String, String> pin;

    @Nullable
    private final Map<String, String> profile1;

    @Nullable
    private final Map<String, String> profile2;

    @Nullable
    private final Map<String, String> profileGlueText;

    @Nullable
    private final Map<String, String> qr;

    public StringsTextModel(@Nullable Map<String, String> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3, @Nullable Map<String, String> map4, @Nullable Map<String, String> map5, @Nullable Map<String, String> map6, @Nullable Map<String, String> map7, @Nullable Map<String, String> map8, @Nullable Map<String, String> map9) {
        this.childAuth = map;
        this.fingerprint = map2;
        this.fnf1 = map3;
        this.fnf2 = map4;
        this.pin = map5;
        this.profile1 = map6;
        this.profile2 = map7;
        this.profileGlueText = map8;
        this.qr = map9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StringsTextModel copy$default(StringsTextModel stringsTextModel, Map map, Map map2, Map map3, Map map4, Map map5, Map map6, Map map7, Map map8, Map map9, int i, Object obj) {
        if ((i & 1) != 0) {
            map = stringsTextModel.childAuth;
        }
        if ((i & 2) != 0) {
            map2 = stringsTextModel.fingerprint;
        }
        if ((i & 4) != 0) {
            map3 = stringsTextModel.fnf1;
        }
        if ((i & 8) != 0) {
            map4 = stringsTextModel.fnf2;
        }
        if ((i & 16) != 0) {
            map5 = stringsTextModel.pin;
        }
        if ((i & 32) != 0) {
            map6 = stringsTextModel.profile1;
        }
        if ((i & 64) != 0) {
            map7 = stringsTextModel.profile2;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            map8 = stringsTextModel.profileGlueText;
        }
        if ((i & 256) != 0) {
            map9 = stringsTextModel.qr;
        }
        Map map10 = map8;
        Map map11 = map9;
        Map map12 = map6;
        Map map13 = map7;
        Map map14 = map5;
        Map map15 = map3;
        return stringsTextModel.copy(map, map2, map15, map4, map14, map12, map13, map10, map11);
    }

    @Nullable
    public final Map<String, String> component1() {
        return this.childAuth;
    }

    @Nullable
    public final Map<String, String> component2() {
        return this.fingerprint;
    }

    @Nullable
    public final Map<String, String> component3() {
        return this.fnf1;
    }

    @Nullable
    public final Map<String, String> component4() {
        return this.fnf2;
    }

    @Nullable
    public final Map<String, String> component5() {
        return this.pin;
    }

    @Nullable
    public final Map<String, String> component6() {
        return this.profile1;
    }

    @Nullable
    public final Map<String, String> component7() {
        return this.profile2;
    }

    @Nullable
    public final Map<String, String> component8() {
        return this.profileGlueText;
    }

    @Nullable
    public final Map<String, String> component9() {
        return this.qr;
    }

    @NotNull
    public final StringsTextModel copy(@Nullable Map<String, String> childAuth, @Nullable Map<String, String> fingerprint, @Nullable Map<String, String> fnf1, @Nullable Map<String, String> fnf2, @Nullable Map<String, String> pin, @Nullable Map<String, String> profile1, @Nullable Map<String, String> profile2, @Nullable Map<String, String> profileGlueText, @Nullable Map<String, String> qr) {
        return new StringsTextModel(childAuth, fingerprint, fnf1, fnf2, pin, profile1, profile2, profileGlueText, qr);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StringsTextModel)) {
            return false;
        }
        StringsTextModel stringsTextModel = (StringsTextModel) other;
        return Intrinsics.areEqual(this.childAuth, stringsTextModel.childAuth) && Intrinsics.areEqual(this.fingerprint, stringsTextModel.fingerprint) && Intrinsics.areEqual(this.fnf1, stringsTextModel.fnf1) && Intrinsics.areEqual(this.fnf2, stringsTextModel.fnf2) && Intrinsics.areEqual(this.pin, stringsTextModel.pin) && Intrinsics.areEqual(this.profile1, stringsTextModel.profile1) && Intrinsics.areEqual(this.profile2, stringsTextModel.profile2) && Intrinsics.areEqual(this.profileGlueText, stringsTextModel.profileGlueText) && Intrinsics.areEqual(this.qr, stringsTextModel.qr);
    }

    @Nullable
    public final Map<String, String> getChildAuth() {
        return this.childAuth;
    }

    @Nullable
    public final Map<String, String> getFingerprint() {
        return this.fingerprint;
    }

    @Nullable
    public final Map<String, String> getFnf1() {
        return this.fnf1;
    }

    @Nullable
    public final Map<String, String> getFnf2() {
        return this.fnf2;
    }

    @Nullable
    public final Map<String, String> getPin() {
        return this.pin;
    }

    @Nullable
    public final Map<String, String> getProfile1() {
        return this.profile1;
    }

    @Nullable
    public final Map<String, String> getProfile2() {
        return this.profile2;
    }

    @Nullable
    public final Map<String, String> getProfileGlueText() {
        return this.profileGlueText;
    }

    @Nullable
    public final Map<String, String> getQr() {
        return this.qr;
    }

    public int hashCode() {
        Map<String, String> map = this.childAuth;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, String> map2 = this.fingerprint;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.fnf1;
        int iHashCode3 = (iHashCode2 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, String> map4 = this.fnf2;
        int iHashCode4 = (iHashCode3 + (map4 == null ? 0 : map4.hashCode())) * 31;
        Map<String, String> map5 = this.pin;
        int iHashCode5 = (iHashCode4 + (map5 == null ? 0 : map5.hashCode())) * 31;
        Map<String, String> map6 = this.profile1;
        int iHashCode6 = (iHashCode5 + (map6 == null ? 0 : map6.hashCode())) * 31;
        Map<String, String> map7 = this.profile2;
        int iHashCode7 = (iHashCode6 + (map7 == null ? 0 : map7.hashCode())) * 31;
        Map<String, String> map8 = this.profileGlueText;
        int iHashCode8 = (iHashCode7 + (map8 == null ? 0 : map8.hashCode())) * 31;
        Map<String, String> map9 = this.qr;
        return iHashCode8 + (map9 != null ? map9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StringsTextModel(childAuth=" + this.childAuth + ", fingerprint=" + this.fingerprint + ", fnf1=" + this.fnf1 + ", fnf2=" + this.fnf2 + ", pin=" + this.pin + ", profile1=" + this.profile1 + ", profile2=" + this.profile2 + ", profileGlueText=" + this.profileGlueText + ", qr=" + this.qr + ")";
    }
}
