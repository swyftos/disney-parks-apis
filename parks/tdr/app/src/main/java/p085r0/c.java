package p085r0;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: ResourceCursorAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f19674i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f19675j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LayoutInflater f19676k;

    @Deprecated
    public c(Context context, int i5, Cursor cursor, boolean z4) {
        super(context, cursor, z4);
        this.f19675j = i5;
        this.f19674i = i5;
        this.f19676k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // p085r0.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f19676k.inflate(this.f19675j, viewGroup, false);
    }

    @Override // p085r0.a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f19676k.inflate(this.f19674i, viewGroup, false);
    }
}
