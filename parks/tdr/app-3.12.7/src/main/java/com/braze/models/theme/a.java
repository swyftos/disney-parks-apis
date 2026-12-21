package com.braze.models.theme;

import com.braze.support.JsonUtils;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f24390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f24391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f24392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f24393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f24394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f24395f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f24396g;

    public a(JSONObject messageThemeJson) {
        C4448t.f(messageThemeJson, "messageThemeJson");
        Integer colorIntegerOrNull = JsonUtils.getColorIntegerOrNull(messageThemeJson, "bg_color");
        Integer colorIntegerOrNull2 = JsonUtils.getColorIntegerOrNull(messageThemeJson, "text_color");
        Integer colorIntegerOrNull3 = JsonUtils.getColorIntegerOrNull(messageThemeJson, "close_btn_color");
        Integer colorIntegerOrNull4 = JsonUtils.getColorIntegerOrNull(messageThemeJson, "icon_color");
        Integer colorIntegerOrNull5 = JsonUtils.getColorIntegerOrNull(messageThemeJson, "icon_bg_color");
        Integer colorIntegerOrNull6 = JsonUtils.getColorIntegerOrNull(messageThemeJson, "header_text_color");
        Integer colorIntegerOrNull7 = JsonUtils.getColorIntegerOrNull(messageThemeJson, "frame_color");
        this.f24390a = colorIntegerOrNull;
        this.f24391b = colorIntegerOrNull2;
        this.f24392c = colorIntegerOrNull3;
        this.f24393d = colorIntegerOrNull4;
        this.f24394e = colorIntegerOrNull5;
        this.f24395f = colorIntegerOrNull6;
        this.f24396g = colorIntegerOrNull7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return C4448t.a(this.f24390a, aVar.f24390a) && C4448t.a(this.f24391b, aVar.f24391b) && C4448t.a(this.f24392c, aVar.f24392c) && C4448t.a(this.f24393d, aVar.f24393d) && C4448t.a(this.f24394e, aVar.f24394e) && C4448t.a(this.f24395f, aVar.f24395f) && C4448t.a(this.f24396g, aVar.f24396g);
    }

    public final int hashCode() {
        Integer num = this.f24390a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f24391b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f24392c;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.f24393d;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.f24394e;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.f24395f;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.f24396g;
        return iHashCode6 + (num7 != null ? num7.hashCode() : 0);
    }

    public final String toString() {
        return "InAppMessageTheme(backgroundColor=" + this.f24390a + ", textColor=" + this.f24391b + ", closeButtonColor=" + this.f24392c + ", iconColor=" + this.f24393d + ", iconBackgroundColor=" + this.f24394e + ", headerTextColor=" + this.f24395f + ", frameColor=" + this.f24396g + ")";
    }
}
