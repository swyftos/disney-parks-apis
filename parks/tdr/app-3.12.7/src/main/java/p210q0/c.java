package p210q0;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: ResourceCursorAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f50271i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f50272j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LayoutInflater f50273k;

    @Deprecated
    public c(Context context, int i10, Cursor cursor, boolean z10) {
        super(context, cursor, z10);
        this.f50272j = i10;
        this.f50271i = i10;
        this.f50273k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // p210q0.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f50273k.inflate(this.f50272j, viewGroup, false);
    }

    @Override // p210q0.a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f50273k.inflate(this.f50271i, viewGroup, false);
    }
}
