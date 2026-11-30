package y4;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f23971i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f23972j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LayoutInflater f23973k;

    @Deprecated
    public c(Context context, int i6, Cursor cursor, boolean z6) {
        super(context, cursor, z6);
        this.f23972j = i6;
        this.f23971i = i6;
        this.f23973k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // y4.a
    public View f(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f23973k.inflate(this.f23972j, viewGroup, false);
    }

    @Override // y4.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f23973k.inflate(this.f23971i, viewGroup, false);
    }
}
