package af0;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: loaded from: classes8.dex */
public class e {
    private ImageView a;
    private RecognizerRunnerView b;
    private Drawable c;
    private Drawable d;
    private boolean e;
    private if0.a f;

    public class a implements jf0.a {
        final /* synthetic */ boolean a;

        a(boolean z) {
            this.a = z;
        }

        @Override // jf0.a
        public void a(boolean z) {
            com.microblink.blinkcard.util.b.a(this, "Setting torch to {}. Success: {}", Boolean.valueOf(this.a), Boolean.valueOf(z));
            if (z) {
                e.this.e = this.a;
                e.a(e.this);
                if (e.this.f != null) {
                    e.this.f.c(e.this.e);
                }
            }
        }
    }

    static void a(e eVar) {
        ImageView imageView = eVar.a;
        if (imageView == null) {
            return;
        }
        imageView.post(new g(eVar));
    }

    public void h() {
        RecognizerRunnerView recognizerRunnerView = this.b;
        if (recognizerRunnerView == null) {
            return;
        }
        boolean z = this.e;
        this.e = false;
        boolean zO = recognizerRunnerView.o();
        ImageView imageView = this.a;
        if (imageView != null) {
            if (zO) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        if (zO) {
            ImageView imageView2 = this.a;
            if (imageView2 != null) {
                imageView2.setOnClickListener(new f(this));
            }
            ImageView imageView3 = this.a;
            if (imageView3 != null) {
                imageView3.post(new g(this));
            }
        }
        if0.a aVar = this.f;
        if (aVar != null) {
            aVar.d(zO);
            if (z) {
                this.f.c(this.e);
            }
        }
    }

    public void i(if0.a aVar) {
        this.f = aVar;
    }

    public void j(ImageView imageView, RecognizerRunnerView recognizerRunnerView, Drawable drawable, Drawable drawable2) {
        if (recognizerRunnerView == null) {
            return;
        }
        this.a = imageView;
        this.b = recognizerRunnerView;
        this.c = drawable;
        this.d = drawable2;
        boolean zO = recognizerRunnerView.o();
        ImageView imageView2 = this.a;
        if (imageView2 != null) {
            if (zO) {
                imageView2.setVisibility(0);
            } else {
                imageView2.setVisibility(8);
            }
        }
        if (zO) {
            ImageView imageView3 = this.a;
            if (imageView3 != null) {
                imageView3.setOnClickListener(new f(this));
            }
        } else {
            this.e = false;
        }
        ImageView imageView4 = this.a;
        if (imageView4 == null) {
            return;
        }
        imageView4.post(new g(this));
    }

    public void k(boolean z) {
        RecognizerRunnerView recognizerRunnerView = this.b;
        if (recognizerRunnerView == null) {
            return;
        }
        recognizerRunnerView.I(z, new a(z));
    }
}
