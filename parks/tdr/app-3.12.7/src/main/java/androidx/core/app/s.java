package androidx.core.app;

import android.app.RemoteInput;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: RemoteInput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f17880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence[] f17881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f17882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f17883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f17884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set<String> f17885g;

    /* JADX INFO: compiled from: RemoteInput.java */
    static class a {
        public static RemoteInput a(s sVar) {
            RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(sVar.i()).setLabel(sVar.h()).setChoices(sVar.e()).setAllowFreeFormInput(sVar.c()).addExtras(sVar.g());
            Set<String> setD = sVar.d();
            if (setD != null) {
                Iterator<String> it = setD.iterator();
                while (it.hasNext()) {
                    b.a(builderAddExtras, it.next(), true);
                }
            }
            c.a(builderAddExtras, sVar.f());
            return builderAddExtras.build();
        }
    }

    /* JADX INFO: compiled from: RemoteInput.java */
    static class b {
        static RemoteInput.Builder a(RemoteInput.Builder builder, String str, boolean z10) {
            return builder.setAllowDataType(str, z10);
        }
    }

    /* JADX INFO: compiled from: RemoteInput.java */
    static class c {
        static RemoteInput.Builder a(RemoteInput.Builder builder, int i10) {
            return builder.setEditChoicesBeforeSending(i10);
        }
    }

    static RemoteInput a(s sVar) {
        return a.a(sVar);
    }

    static RemoteInput[] b(s[] sVarArr) {
        if (sVarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[sVarArr.length];
        for (int i10 = 0; i10 < sVarArr.length; i10++) {
            remoteInputArr[i10] = a(sVarArr[i10]);
        }
        return remoteInputArr;
    }

    public boolean c() {
        return this.f17882d;
    }

    public Set<String> d() {
        return this.f17885g;
    }

    public CharSequence[] e() {
        return this.f17881c;
    }

    public int f() {
        return this.f17883e;
    }

    public Bundle g() {
        return this.f17884f;
    }

    public CharSequence h() {
        return this.f17880b;
    }

    public String i() {
        return this.f17879a;
    }

    public boolean j() {
        if (c()) {
            return false;
        }
        return ((e() != null && e().length != 0) || d() == null || d().isEmpty()) ? false : true;
    }
}
