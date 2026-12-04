package M3;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ImageHeaderParserRegistry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ImageHeaderParser> f3020a = new ArrayList();

    public synchronized void a(ImageHeaderParser imageHeaderParser) {
        this.f3020a.add(imageHeaderParser);
    }

    public synchronized List<ImageHeaderParser> b() {
        return this.f3020a;
    }
}
