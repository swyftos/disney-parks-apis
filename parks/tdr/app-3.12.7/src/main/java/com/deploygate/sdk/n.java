package com.deploygate.sdk;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: SendLogcatRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class n extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<String> f25615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f25616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f25617e;

    /* JADX INFO: compiled from: SendLogcatRequest.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25618a;

        static {
            int[] iArr = new int[b.values().length];
            f25618a = iArr;
            try {
                iArr[b.Beginning.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25618a[b.Content.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25618a[b.Termination.ordinal()] = 3;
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
            int i10 = a.f25618a[ordinal()];
            if (i10 == 1) {
                return "beginning";
            }
            if (i10 == 2) {
                return "content";
            }
            if (i10 == 3) {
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
        bundle.putStringArrayList("log", this.f25615c);
        bundle.putString("e.bundle-position", this.f25616d.g());
    }

    int e() {
        int i10 = this.f25617e;
        this.f25617e = i10 + 1;
        return i10;
    }

    List<n> f(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "split count must be greater than 1 but %d", Integer.valueOf(i10)));
        }
        if (i10 == 1 || this.f25616d != b.Content) {
            return Collections.singletonList(this);
        }
        int size = this.f25615c.size();
        if (i10 >= size) {
            i10 = size;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = size / i10;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            arrayList.add(new n(this.f25594a, this.f25615c.subList(i13, i12 == i10 + (-1) ? size : i13 + i11), b.Content));
            i12++;
            i13 += i11;
        }
        return arrayList;
    }

    private n(String str, List<String> list, b bVar) {
        super(str);
        this.f25615c = list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list);
        this.f25616d = bVar;
    }
}
