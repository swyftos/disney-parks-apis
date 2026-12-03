package com.deploygate.sdk;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: SendLogcatRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class n extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<String> f16137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f16138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16139e;

    /* JADX INFO: compiled from: SendLogcatRequest.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16140a;

        static {
            int[] iArr = new int[b.values().length];
            f16140a = iArr;
            try {
                iArr[b.Beginning.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16140a[b.Content.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16140a[b.Termination.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: SendLogcatRequest.java */
    enum b {
        Beginning,
        Content,
        Termination;

        /* JADX INFO: Access modifiers changed from: private */
        public String g() {
            int i5 = a.f16140a[ordinal()];
            if (i5 == 1) {
                return "beginning";
            }
            if (i5 == 2) {
                return "content";
            }
            if (i5 == 3) {
                return "termination";
            }
            throw new IllegalStateException(String.format(Locale.US, "%s is not mapped", name()));
        }
    }

    n(String str, List<String> list) {
        this(str, list, b.Content);
    }

    public static n c(String str) {
        return new n(str, new ArrayList(), b.Beginning);
    }

    public static n d(String str) {
        return new n(str, new ArrayList(), b.Termination);
    }

    @Override // com.deploygate.sdk.k
    void a(Bundle bundle) {
        bundle.putStringArrayList("log", this.f16137c);
        bundle.putString("e.bundle-position", this.f16138d.g());
    }

    int e() {
        int i5 = this.f16139e;
        this.f16139e = i5 + 1;
        return i5;
    }

    List<n> f(int i5) {
        if (i5 <= 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "split count must be greater than 1 but %d", Integer.valueOf(i5)));
        }
        if (i5 == 1 || this.f16138d != b.Content) {
            return Collections.singletonList(this);
        }
        int size = this.f16137c.size();
        if (i5 >= size) {
            i5 = size;
        }
        ArrayList arrayList = new ArrayList();
        int i6 = size / i5;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i5) {
            arrayList.add(new n(this.f16116a, this.f16137c.subList(i8, i7 == i5 + (-1) ? size : i8 + i6), b.Content));
            i7++;
            i8 += i6;
        }
        return arrayList;
    }

    private n(String str, List<String> list, b bVar) {
        super(str);
        this.f16137c = list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list);
        this.f16138d = bVar;
    }
}
