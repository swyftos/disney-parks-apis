package V3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.id.android.R$id;
import com.disney.id.android.R$layout;

/* JADX INFO: compiled from: ActivityLightboxBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements Z1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FrameLayout f11916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f11917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f11918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f11919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f11920e;

    private a(FrameLayout frameLayout, TextView textView, FrameLayout frameLayout2, ImageView imageView, FrameLayout frameLayout3) {
        this.f11916a = frameLayout;
        this.f11917b = textView;
        this.f11918c = frameLayout2;
        this.f11919d = imageView;
        this.f11920e = frameLayout3;
    }

    public static a a(View view) {
        int i10 = R$id.force_version_message;
        TextView textView = (TextView) Z1.b.a(view, i10);
        if (textView != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            i10 = R$id.oneid_lightbox_background;
            ImageView imageView = (ImageView) Z1.b.a(view, i10);
            if (imageView != null) {
                i10 = R$id.oneid_loader_view;
                FrameLayout frameLayout2 = (FrameLayout) Z1.b.a(view, i10);
                if (frameLayout2 != null) {
                    return new a(frameLayout, textView, frameLayout, imageView, frameLayout2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static a c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static a d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_lightbox, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public FrameLayout b() {
        return this.f11916a;
    }
}
