package com.braze.models.theme;

import com.braze.support.JsonUtils;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f24397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f24398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f24399c;

    public b(JSONObject buttonThemeJson) {
        C4448t.f(buttonThemeJson, "buttonThemeJson");
        Integer colorIntegerOrNull = JsonUtils.getColorIntegerOrNull(buttonThemeJson, "bg_color");
        Integer colorIntegerOrNull2 = JsonUtils.getColorIntegerOrNull(buttonThemeJson, "text_color");
        Integer colorIntegerOrNull3 = JsonUtils.getColorIntegerOrNull(buttonThemeJson, "border_color");
        this.f24397a = colorIntegerOrNull;
        this.f24398b = colorIntegerOrNull2;
        this.f24399c = colorIntegerOrNull3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return C4448t.a(this.f24397a, bVar.f24397a) && C4448t.a(this.f24398b, bVar.f24398b) && C4448t.a(this.f24399c, bVar.f24399c);
    }

    public final int hashCode() {
        Integer num = this.f24397a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f24398b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f24399c;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        return "MessageButtonTheme(backgroundColor=" + this.f24397a + ", textColor=" + this.f24398b + ", borderColor=" + this.f24399c + ")";
    }
}
