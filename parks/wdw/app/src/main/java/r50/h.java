package r50;

import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import p50.k;
import p50.l;

/* JADX INFO: loaded from: classes23.dex */
public final class h implements z9.a {
    public final TextureView previewView;
    public final FrameLayout qrScannerView;
    private final FrameLayout rootView;
    public final ImageView scannerBackgroundImage;
    public final TextView scannerMessage;

    private h(FrameLayout frameLayout, TextureView textureView, FrameLayout frameLayout2, ImageView imageView, TextView textView) {
        this.rootView = frameLayout;
        this.previewView = textureView;
        this.qrScannerView = frameLayout2;
        this.scannerBackgroundImage = imageView;
        this.scannerMessage = textView;
    }

    public static h a(View view) {
        int i = k.preview_view;
        TextureView textureView = (TextureView) z9.b.a(view, i);
        if (textureView != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            i = k.scanner_background_image;
            ImageView imageView = (ImageView) z9.b.a(view, i);
            if (imageView != null) {
                i = k.scanner_message;
                TextView textView = (TextView) z9.b.a(view, i);
                if (textView != null) {
                    return new h(frameLayout, textureView, frameLayout, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static h c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(l.view_qr_code_scanner, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
