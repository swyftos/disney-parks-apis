package c5;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f10450i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f10451j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LayoutInflater f10452k;

    @Deprecated
    public c(Context context, int i6, Cursor cursor, boolean z5) {
        super(context, cursor, z5);
        this.f10451j = i6;
        this.f10450i = i6;
        this.f10452k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // c5.a
    public View f(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f10452k.inflate(this.f10451j, viewGroup, false);
    }

    @Override // c5.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f10452k.inflate(this.f10450i, viewGroup, false);
    }
}
