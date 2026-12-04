package android.support.v4.media.session;

import androidx.media.AudioAttributesCompat;

/* JADX INFO: compiled from: MediaControllerCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioAttributesCompat f5774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5777e;

    a(int i5, int i6, int i7, int i8, int i9) {
        this(i5, new AudioAttributesCompat.a().b(i6).a(), i7, i8, i9);
    }

    a(int i5, AudioAttributesCompat audioAttributesCompat, int i6, int i7, int i8) {
        this.f5773a = i5;
        this.f5774b = audioAttributesCompat;
        this.f5775c = i6;
        this.f5776d = i7;
        this.f5777e = i8;
    }
}
