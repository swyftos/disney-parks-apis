package android.support.v4.media.session;

import androidx.media.AudioAttributesCompat;

/* JADX INFO: compiled from: MediaControllerCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioAttributesCompat f15126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f15129e;

    a(int i10, int i11, int i12, int i13, int i14) {
        this(i10, new AudioAttributesCompat.a().b(i11).a(), i12, i13, i14);
    }

    a(int i10, AudioAttributesCompat audioAttributesCompat, int i11, int i12, int i13) {
        this.f15125a = i10;
        this.f15126b = audioAttributesCompat;
        this.f15127c = i11;
        this.f15128d = i12;
        this.f15129e = i13;
    }
}
