package p098u;

import androidx.camera.core.impl.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p112x.G;

/* JADX INFO: renamed from: u.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureBundles.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1401w {

    /* JADX INFO: renamed from: u.w$a */
    /* JADX INFO: compiled from: CaptureBundles.java */
    static final class a implements G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<j> f20152a;

        a(List<j> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Cannot set an empty CaptureStage list.");
            }
            this.f20152a = Collections.unmodifiableList(new ArrayList(list));
        }

        @Override // p112x.G
        public List<j> a() {
            return this.f20152a;
        }
    }

    static G a(j... jVarArr) {
        return new a(Arrays.asList(jVarArr));
    }

    public static G b() {
        return a(new j.a());
    }
}
