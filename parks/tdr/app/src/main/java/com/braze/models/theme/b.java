package com.braze.models.theme;

import com.braze.support.JsonUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f14919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f14920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f14921c;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public b(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        t.f(jSONObject, "buttonThemeJson");
        Integer colorIntegerOrNull = JsonUtils.getColorIntegerOrNull(jSONObject, "bg_color");
        Integer colorIntegerOrNull2 = JsonUtils.getColorIntegerOrNull(jSONObject, "text_color");
        Integer colorIntegerOrNull3 = JsonUtils.getColorIntegerOrNull(jSONObject, "border_color");
        this.f14919a = colorIntegerOrNull;
        this.f14920b = colorIntegerOrNull2;
        this.f14921c = colorIntegerOrNull3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return t.a(this.f14919a, bVar.f14919a) && t.a(this.f14920b, bVar.f14920b) && t.a(this.f14921c, bVar.f14921c);
    }

    public final int hashCode() {
        Integer num = this.f14919a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f14920b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f14921c;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        return "MessageButtonTheme(backgroundColor=" + this.f14919a + ", textColor=" + this.f14920b + ", borderColor=" + this.f14921c + ")";
    }
}
