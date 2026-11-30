package q6;

import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class k {
    private final HashSet<MediaCodec> a;
    private final b b;
    private LoudnessCodecController c;

    class a implements LoudnessCodecController.OnLoudnessCodecUpdateListener {
        a() {
        }

        public Bundle onLoudnessCodecUpdate(MediaCodec mediaCodec, Bundle bundle) {
            return k.this.b.b(bundle);
        }
    }

    public interface b {
        public static final b a = new b() { // from class: q6.l
            @Override // q6.k.b
            public final Bundle b(Bundle bundle) {
                return k.b.a(bundle);
            }
        };

        static /* synthetic */ Bundle a(Bundle bundle) {
            return bundle;
        }

        Bundle b(Bundle bundle);
    }

    public k() {
        this(b.a);
    }

    public void b(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController = this.c;
        if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
            com.google.common.base.p.y(this.a.add(mediaCodec));
        }
    }

    public void c() {
        this.a.clear();
        LoudnessCodecController loudnessCodecController = this.c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    public void d(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!this.a.remove(mediaCodec) || (loudnessCodecController = this.c) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    public void e(int i) {
        LoudnessCodecController loudnessCodecController = this.c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.c = null;
        }
        LoudnessCodecController loudnessCodecControllerCreate = LoudnessCodecController.create(i, com.google.common.util.concurrent.r.a(), new a());
        this.c = loudnessCodecControllerCreate;
        Iterator<MediaCodec> it = this.a.iterator();
        while (it.hasNext()) {
            if (!loudnessCodecControllerCreate.addMediaCodec(it.next())) {
                it.remove();
            }
        }
    }

    public k(b bVar) {
        this.a = new HashSet<>();
        this.b = bVar;
    }
}
