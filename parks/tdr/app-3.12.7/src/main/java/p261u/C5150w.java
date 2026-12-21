package p261u;

import androidx.camera.core.impl.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p300x.G;

/* JADX INFO: renamed from: u.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureBundles.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C5150w {

    /* JADX INFO: renamed from: u.w$a */
    /* JADX INFO: compiled from: CaptureBundles.java */
    static final class a implements G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<j> f54833a;

        a(List<j> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Cannot set an empty CaptureStage list.");
            }
            this.f54833a = Collections.unmodifiableList(new ArrayList(list));
        }

        @Override // p300x.G
        public List<j> a() {
            return this.f54833a;
        }
    }

    static G a(j... jVarArr) {
        return new a(Arrays.asList(jVarArr));
    }

    public static G b() {
        return a(new j.a());
    }
}
