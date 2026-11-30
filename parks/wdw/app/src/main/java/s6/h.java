package s6;

import android.net.Uri;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.StreamKey;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public final class h extends i {
    public static final h n;
    public final List<Uri> d;
    public final List<b> e;
    public final List<a> f;
    public final List<a> g;
    public final List<a> h;
    public final List<a> i;
    public final androidx.media3.common.a j;
    public final List<androidx.media3.common.a> k;
    public final Map<String, String> l;
    public final List<DrmInitData> m;

    public static final class a {
        public final Uri a;
        public final androidx.media3.common.a b;
        public final String c;
        public final String d;

        public a(Uri uri, androidx.media3.common.a aVar, String str, String str2) {
            this.a = uri;
            this.b = aVar;
            this.c = str;
            this.d = str2;
        }
    }

    public static final class b {
        public final Uri a;
        public final androidx.media3.common.a b;
        public final String c;
        public final String d;
        public final String e;
        public final String f;

        public b(Uri uri, androidx.media3.common.a aVar, String str, String str2, String str3, String str4) {
            this.a = uri;
            this.b = aVar;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = str4;
        }

        public static b b(Uri uri) {
            return new b(uri, new androidx.media3.common.a.b().j0("0").W("application/x-mpegURL").P(), null, null, null, null);
        }

        public b a(androidx.media3.common.a aVar) {
            return new b(this.a, aVar, this.c, this.d, this.e, this.f);
        }
    }

    static {
        List list = Collections.EMPTY_LIST;
        n = new h(ResidentOffersDataFactory.EMPTY_STRING, list, list, list, list, list, list, null, list, false, Collections.EMPTY_MAP, list);
    }

    public h(String str, List<String> list, List<b> list2, List<a> list3, List<a> list4, List<a> list5, List<a> list6, androidx.media3.common.a aVar, List<androidx.media3.common.a> list7, boolean z, Map<String, String> map, List<DrmInitData> list8) {
        super(str, list, z);
        this.d = Collections.unmodifiableList(e(list2, list3, list4, list5, list6));
        this.e = Collections.unmodifiableList(list2);
        this.f = Collections.unmodifiableList(list3);
        this.g = Collections.unmodifiableList(list4);
        this.h = Collections.unmodifiableList(list5);
        this.i = Collections.unmodifiableList(list6);
        this.j = aVar;
        this.k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.l = Collections.unmodifiableMap(map);
        this.m = Collections.unmodifiableList(list8);
    }

    private static void a(List<a> list, List<Uri> list2) {
        for (int i = 0; i < list.size(); i++) {
            Uri uri = list.get(i).a;
            if (uri != null && !list2.contains(uri)) {
                list2.add(uri);
            }
        }
    }

    private static <T> List<T> c(List<T> list, int i, List<StreamKey> list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            T t = list.get(i2);
            for (int i3 = 0; i3 < list2.size(); i3++) {
                StreamKey streamKey = list2.get(i3);
                if (streamKey.b == i && streamKey.c == i2) {
                    arrayList.add(t);
                    break;
                }
            }
        }
        return arrayList;
    }

    public static h d(String str) {
        List listSingletonList = Collections.singletonList(b.b(Uri.parse(str)));
        List list = Collections.EMPTY_LIST;
        return new h(ResidentOffersDataFactory.EMPTY_STRING, list, listSingletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list);
    }

    private static List<Uri> e(List<b> list, List<a> list2, List<a> list3, List<a> list4, List<a> list5) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            Uri uri = list.get(i).a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        a(list2, arrayList);
        a(list3, arrayList);
        a(list4, arrayList);
        a(list5, arrayList);
        return arrayList;
    }

    @Override // w6.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h copy(List<StreamKey> list) {
        String str = this.a;
        List<String> list2 = this.b;
        List listC = c(this.e, 0, list);
        List list3 = Collections.EMPTY_LIST;
        return new h(str, list2, listC, list3, c(this.g, 1, list), c(this.h, 2, list), list3, this.j, this.k, this.c, this.l, this.m);
    }
}
