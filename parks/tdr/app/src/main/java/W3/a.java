package W3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.id.android.R$id;
import com.disney.id.android.R$layout;

/* JADX INFO: compiled from: ActivityLightboxBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements p003a2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FrameLayout f4723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f4724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f4725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f4726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f4727e;

    private a(FrameLayout frameLayout, TextView textView, FrameLayout frameLayout2, ImageView imageView, FrameLayout frameLayout3) {
        this.f4723a = frameLayout;
        this.f4724b = textView;
        this.f4725c = frameLayout2;
        this.f4726d = imageView;
        this.f4727e = frameLayout3;
    }

    public static a a(View view) {
        int i5 = R$id.force_version_message;
        TextView textView = (TextView) p003a2.b.a(view, i5);
        if (textView != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            i5 = R$id.oneid_lightbox_background;
            ImageView imageView = (ImageView) p003a2.b.a(view, i5);
            if (imageView != null) {
                i5 = R$id.oneid_loader_view;
                FrameLayout frameLayout2 = (FrameLayout) p003a2.b.a(view, i5);
                if (frameLayout2 != null) {
                    return new a(frameLayout, textView, frameLayout, imageView, frameLayout2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i5)));
    }

    public static a c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static a d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_lightbox, viewGroup, false);
        if (z4) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public FrameLayout b() {
        return this.f4723a;
    }
}
