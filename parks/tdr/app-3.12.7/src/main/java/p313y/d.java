package p313y;

import android.util.Size;
import java.util.Comparator;

/* JADX INFO: compiled from: CompareSizesByArea.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d implements Comparator<Size> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f60735a;

    public d() {
        this(false);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Size size, Size size2) {
        int iSignum = Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
        return this.f60735a ? iSignum * (-1) : iSignum;
    }

    public d(boolean z10) {
        this.f60735a = z10;
    }
}
