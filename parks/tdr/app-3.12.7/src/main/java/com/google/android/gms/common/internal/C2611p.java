package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.common.R$string;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C2611p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f26761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f26762b;

    public C2611p(Context context) {
        C2608m.l(context);
        Resources resources = context.getResources();
        this.f26761a = resources;
        this.f26762b = resources.getResourcePackageName(R$string.common_google_play_services_unknown_issue);
    }

    public String a(String str) {
        int identifier = this.f26761a.getIdentifier(str, "string", this.f26762b);
        if (identifier == 0) {
            return null;
        }
        return this.f26761a.getString(identifier);
    }
}
