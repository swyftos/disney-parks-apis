package p333z6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.maps.android.R$id;
import com.google.maps.android.R$layout;
import com.google.maps.android.R$style;
import com.google.maps.android.ui.RotationLayout;

/* JADX INFO: compiled from: IconGenerator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f61324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewGroup f61325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RotationLayout f61326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f61327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f61328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f61329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f61330g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f61331h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f61332i;

    public b(Context context) {
        this.f61324a = context;
        this.f61332i = new a(context);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R$layout.amu_text_bubble, (ViewGroup) null);
        this.f61325b = viewGroup;
        RotationLayout rotationLayout = (RotationLayout) viewGroup.getChildAt(0);
        this.f61326c = rotationLayout;
        TextView textView = (TextView) rotationLayout.findViewById(R$id.amu_text);
        this.f61327d = textView;
        this.f61328e = textView;
        h(1);
    }

    private static int a(int i10) {
        if (i10 == 3) {
            return -3407872;
        }
        if (i10 == 4) {
            return -16737844;
        }
        if (i10 == 5) {
            return -10053376;
        }
        if (i10 != 6) {
            return i10 != 7 ? -1 : -30720;
        }
        return -6736948;
    }

    private static int b(int i10) {
        return (i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? R$style.amu_Bubble_TextAppearance_Light : R$style.amu_Bubble_TextAppearance_Dark;
    }

    public Bitmap c() {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f61325b.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredWidth = this.f61325b.getMeasuredWidth();
        int measuredHeight = this.f61325b.getMeasuredHeight();
        this.f61325b.layout(0, 0, measuredWidth, measuredHeight);
        int i10 = this.f61329f;
        if (i10 == 1 || i10 == 3) {
            measuredHeight = this.f61325b.getMeasuredWidth();
            measuredWidth = this.f61325b.getMeasuredHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.eraseColor(0);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int i11 = this.f61329f;
        if (i11 == 1) {
            canvas.translate(measuredWidth, 0.0f);
            canvas.rotate(90.0f);
        } else if (i11 == 2) {
            canvas.rotate(180.0f, measuredWidth / 2, measuredHeight / 2);
        } else if (i11 == 3) {
            canvas.translate(0.0f, measuredHeight);
            canvas.rotate(270.0f);
        }
        this.f61325b.draw(canvas);
        return bitmapCreateBitmap;
    }

    public Bitmap d(CharSequence charSequence) {
        TextView textView = this.f61327d;
        if (textView != null) {
            textView.setText(charSequence);
        }
        return c();
    }

    public void e(Drawable drawable) {
        this.f61325b.setBackgroundDrawable(drawable);
        if (drawable == null) {
            this.f61325b.setPadding(0, 0, 0, 0);
            return;
        }
        Rect rect = new Rect();
        drawable.getPadding(rect);
        this.f61325b.setPadding(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void f(int i10) {
        this.f61332i.a(i10);
        e(this.f61332i);
    }

    public void g(View view) {
        this.f61326c.removeAllViews();
        this.f61326c.addView(view);
        this.f61328e = view;
        View viewFindViewById = this.f61326c.findViewById(R$id.amu_text);
        this.f61327d = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
    }

    public void h(int i10) {
        f(a(i10));
        j(this.f61324a, b(i10));
    }

    public void i(int i10) {
        j(this.f61324a, i10);
    }

    public void j(Context context, int i10) {
        TextView textView = this.f61327d;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }
}
