package com.braze.models.theme;

import com.braze.support.JsonUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f14912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f14913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f14914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f14915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f14916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f14917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f14918g;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public a(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        t.f(jSONObject, "messageThemeJson");
        Integer colorIntegerOrNull = JsonUtils.getColorIntegerOrNull(jSONObject, "bg_color");
        Integer colorIntegerOrNull2 = JsonUtils.getColorIntegerOrNull(jSONObject, "text_color");
        Integer colorIntegerOrNull3 = JsonUtils.getColorIntegerOrNull(jSONObject, "close_btn_color");
        Integer colorIntegerOrNull4 = JsonUtils.getColorIntegerOrNull(jSONObject, "icon_color");
        Integer colorIntegerOrNull5 = JsonUtils.getColorIntegerOrNull(jSONObject, "icon_bg_color");
        Integer colorIntegerOrNull6 = JsonUtils.getColorIntegerOrNull(jSONObject, "header_text_color");
        Integer colorIntegerOrNull7 = JsonUtils.getColorIntegerOrNull(jSONObject, "frame_color");
        this.f14912a = colorIntegerOrNull;
        this.f14913b = colorIntegerOrNull2;
        this.f14914c = colorIntegerOrNull3;
        this.f14915d = colorIntegerOrNull4;
        this.f14916e = colorIntegerOrNull5;
        this.f14917f = colorIntegerOrNull6;
        this.f14918g = colorIntegerOrNull7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return t.a(this.f14912a, aVar.f14912a) && t.a(this.f14913b, aVar.f14913b) && t.a(this.f14914c, aVar.f14914c) && t.a(this.f14915d, aVar.f14915d) && t.a(this.f14916e, aVar.f14916e) && t.a(this.f14917f, aVar.f14917f) && t.a(this.f14918g, aVar.f14918g);
    }

    public final int hashCode() {
        Integer num = this.f14912a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f14913b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f14914c;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.f14915d;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.f14916e;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.f14917f;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.f14918g;
        return iHashCode6 + (num7 != null ? num7.hashCode() : 0);
    }

    public final String toString() {
        return "InAppMessageTheme(backgroundColor=" + this.f14912a + ", textColor=" + this.f14913b + ", closeButtonColor=" + this.f14914c + ", iconColor=" + this.f14915d + ", iconBackgroundColor=" + this.f14916e + ", headerTextColor=" + this.f14917f + ", frameColor=" + this.f14918g + ")";
    }
}
