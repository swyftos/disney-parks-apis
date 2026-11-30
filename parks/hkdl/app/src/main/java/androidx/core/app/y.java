package androidx.core.app;

import android.app.RemoteInput;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f7376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence[] f7377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f7378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f7379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f7380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set<String> f7381g;

    static class a {
        public static RemoteInput a(y yVar) {
            RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(yVar.i()).setLabel(yVar.h()).setChoices(yVar.e()).setAllowFreeFormInput(yVar.c()).addExtras(yVar.g());
            Set<String> setD = yVar.d();
            if (setD != null) {
                Iterator<String> it = setD.iterator();
                while (it.hasNext()) {
                    b.a(builderAddExtras, it.next(), true);
                }
            }
            c.a(builderAddExtras, yVar.f());
            return builderAddExtras.build();
        }
    }

    static class b {
        static RemoteInput.Builder a(RemoteInput.Builder builder, String str, boolean z6) {
            return builder.setAllowDataType(str, z6);
        }
    }

    static class c {
        static RemoteInput.Builder a(RemoteInput.Builder builder, int i6) {
            return builder.setEditChoicesBeforeSending(i6);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f7382a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f7385d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence[] f7386e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<String> f7383b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Bundle f7384c = new Bundle();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f7387f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f7388g = 0;

        public d(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Result key can't be null");
            }
            this.f7382a = str;
        }

        public y a() {
            return new y(this.f7382a, this.f7385d, this.f7386e, this.f7387f, this.f7388g, this.f7384c, this.f7383b);
        }

        public d b(CharSequence charSequence) {
            this.f7385d = charSequence;
            return this;
        }
    }

    y(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z6, int i6, Bundle bundle, Set<String> set) {
        this.f7375a = str;
        this.f7376b = charSequence;
        this.f7377c = charSequenceArr;
        this.f7378d = z6;
        this.f7379e = i6;
        this.f7380f = bundle;
        this.f7381g = set;
        if (f() == 2 && !c()) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    static RemoteInput a(y yVar) {
        return a.a(yVar);
    }

    static RemoteInput[] b(y[] yVarArr) {
        if (yVarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[yVarArr.length];
        for (int i6 = 0; i6 < yVarArr.length; i6++) {
            remoteInputArr[i6] = a(yVarArr[i6]);
        }
        return remoteInputArr;
    }

    public boolean c() {
        return this.f7378d;
    }

    public Set<String> d() {
        return this.f7381g;
    }

    public CharSequence[] e() {
        return this.f7377c;
    }

    public int f() {
        return this.f7379e;
    }

    public Bundle g() {
        return this.f7380f;
    }

    public CharSequence h() {
        return this.f7376b;
    }

    public String i() {
        return this.f7375a;
    }

    public boolean j() {
        if (c()) {
            return false;
        }
        return ((e() != null && e().length != 0) || d() == null || d().isEmpty()) ? false : true;
    }
}
