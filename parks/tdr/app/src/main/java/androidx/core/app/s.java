package androidx.core.app;

import android.app.RemoteInput;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: RemoteInput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f8528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence[] f8529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f8530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f8531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f8532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set<String> f8533g;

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
        static RemoteInput.Builder a(RemoteInput.Builder builder, String str, boolean z4) {
            return builder.setAllowDataType(str, z4);
        }
    }

    /* JADX INFO: compiled from: RemoteInput.java */
    static class c {
        static RemoteInput.Builder a(RemoteInput.Builder builder, int i5) {
            return builder.setEditChoicesBeforeSending(i5);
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
        for (int i5 = 0; i5 < sVarArr.length; i5++) {
            remoteInputArr[i5] = a(sVarArr[i5]);
        }
        return remoteInputArr;
    }

    public boolean c() {
        return this.f8530d;
    }

    public Set<String> d() {
        return this.f8533g;
    }

    public CharSequence[] e() {
        return this.f8529c;
    }

    public int f() {
        return this.f8531e;
    }

    public Bundle g() {
        return this.f8532f;
    }

    public CharSequence h() {
        return this.f8528b;
    }

    public String i() {
        return this.f8527a;
    }

    public boolean j() {
        if (c()) {
            return false;
        }
        return ((e() != null && e().length != 0) || d() == null || d().isEmpty()) ? false : true;
    }
}
