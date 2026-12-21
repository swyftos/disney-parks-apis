package co.ujet.android.libs.materialcamera.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.Toast;
import co.ujet.android.R;
import co.ujet.android.libs.materialcamera.util.ImageUtil;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class StillshotPreviewFragment extends BaseGalleryFragment {
    public ImageView g;
    public Bitmap h;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() == R.id.retry) {
            this.a.c(this.c);
        } else if (view.getId() == R.id.confirm) {
            this.a.b(this.c);
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.ujet_mcam_fragment_stillshot, viewGroup, false);
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseGalleryFragment
    public final void onDestroyView() {
        Bitmap bitmap = this.h;
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                this.h.recycle();
                this.h = null;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        this.g = null;
        super.onDestroyView();
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseGalleryFragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.g = (ImageView) view.findViewById(R.id.stillshot_imageview);
        this.f.setText(this.a.Q0());
        this.e.setText(this.a.x0());
        this.e.setOnClickListener(this);
        this.f.setOnClickListener(this);
        this.g.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: co.ujet.android.libs.materialcamera.internal.StillshotPreviewFragment.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                StillshotPreviewFragment stillshotPreviewFragment = StillshotPreviewFragment.this;
                if (stillshotPreviewFragment.g != null) {
                    if (stillshotPreviewFragment.isAdded()) {
                        StillshotPreviewFragment stillshotPreviewFragment2 = StillshotPreviewFragment.this;
                        int measuredWidth = stillshotPreviewFragment2.g.getMeasuredWidth();
                        int measuredHeight = stillshotPreviewFragment2.g.getMeasuredHeight();
                        if (stillshotPreviewFragment2.h == null) {
                            stillshotPreviewFragment2.h = ImageUtil.a(stillshotPreviewFragment2.c.getPath(), measuredWidth, measuredHeight);
                        }
                        Bitmap bitmap = stillshotPreviewFragment2.h;
                        if (bitmap == null) {
                            stillshotPreviewFragment2.getString(R.string.ujet_mcam_image_preview_error_title);
                            Toast.makeText((Context) stillshotPreviewFragment2.getActivity(), (CharSequence) stillshotPreviewFragment2.getString(R.string.ujet_mcam_image_preview_error_message), 1).show();
                        } else {
                            stillshotPreviewFragment2.g.setImageBitmap(bitmap);
                        }
                    }
                    StillshotPreviewFragment.this.g.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                return true;
            }
        });
    }
}
