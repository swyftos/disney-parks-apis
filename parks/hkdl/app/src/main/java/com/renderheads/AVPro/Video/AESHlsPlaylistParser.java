package com.renderheads.AVPro.Video;

import android.net.Uri;
import androidx.media3.exoplayer.upstream.o;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import o6.f;
import o6.i;
import o6.j;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class AESHlsPlaylistParser implements o.a<i> {
    private final j m_HlsPlaylistParser = new j();
    private final String m_Key;

    public final class SegmentFactory {
        public final ArrayList aOldSegments = new ArrayList();
        public final ArrayList aNewSegments = new ArrayList();

        public final f.f GetSegment(f.f fVar, String str) {
            f.f fVar2;
            if (fVar == null) {
                fVar2 = null;
                break;
            }
            int i = 0;
            while (true) {
                if (i >= this.aOldSegments.size()) {
                    fVar2 = null;
                    break;
                }
                f.f fVar3 = (f.f) this.aOldSegments.get(i);
                if (fVar3 != null && fVar3 == fVar) {
                    fVar2 = (f.f) this.aNewSegments.get(i);
                    break;
                }
                i++;
            }
            if (fVar2 != null) {
                return fVar2;
            }
            f.f fVar4 = new f.f(((f.g) fVar).a, ((f.g) fVar).i, ((f.g) fVar).j, str, ((f.g) fVar).h);
            this.aOldSegments.add(fVar);
            this.aNewSegments.add(fVar4);
            return fVar4;
        }
    }

    public AESHlsPlaylistParser(String str) {
        this.m_Key = str;
    }

    public i parse(Uri uri, InputStream inputStream) throws IllegalAccessException {
        Object obj;
        Object objNewInstance;
        String str;
        String str2;
        int i;
        SegmentFactory segmentFactory;
        int i2;
        String str3;
        SegmentFactory segmentFactory2;
        int i3;
        f.f fVar;
        int i4;
        int i5;
        List list;
        String path = uri.getPath();
        String str4 = this.m_Key;
        if (str4 == null) {
            str4 = "";
        }
        AVPLog.Debug("AesHlsPlaylistParser.parse - uri: {0}, key: {1}", path, str4);
        j jVar = this.m_HlsPlaylistParser;
        i iVarI = jVar != null ? jVar.i(uri, inputStream) : null;
        boolean z = iVarI instanceof f;
        String str5 = this.m_Key;
        if ((z & (str5 != null)) && !str5.isEmpty()) {
            String str6 = "data:application/octet-stream;base64," + this.m_Key;
            AVPLog.Debug("AesHlsPlaylistParser.parse - newURI: {0}", str6);
            iVarI = (f) iVarI;
            List list2 = ((f) iVarI).r;
            int size = list2 != null ? list2.size() : 0;
            List arrayList = size > 0 ? new ArrayList() : ((f) iVarI).r;
            SegmentFactory segmentFactory3 = new SegmentFactory();
            int i6 = 0;
            while (i6 < size) {
                f.f fVar2 = (f.f) ((f) iVarI).r.get(i6);
                if (fVar2 != null) {
                    f.f fVar3 = ((f.g) fVar2).b;
                    f.f fVarGetSegment = fVar3 != null ? segmentFactory3.GetSegment(fVar3, str6) : null;
                    List list3 = fVar2.m;
                    int size2 = list3 != null ? list3.size() : 0;
                    List arrayList2 = size2 > 0 ? new ArrayList() : fVar2.m;
                    int i7 = 0;
                    while (i7 < size2) {
                        f.d dVar = (f.d) fVar2.m.get(i7);
                        if (dVar != null) {
                            f.f fVar4 = ((f.g) dVar).b;
                            String str7 = str6;
                            segmentFactory2 = segmentFactory3;
                            i5 = i7;
                            i4 = size2;
                            fVar = fVar2;
                            str3 = str7;
                            i3 = i6;
                            list = arrayList2;
                            list.add(new f.d(((f.g) dVar).a, fVar4 != null ? segmentFactory3.GetSegment(fVar4, str6) : null, ((f.g) dVar).c, ((f.g) dVar).d, ((f.g) dVar).e, ((f.g) dVar).f, str3, ((f.g) dVar).h, ((f.g) dVar).i, ((f.g) dVar).j, ((f.g) dVar).k, dVar.l, dVar.m));
                        } else {
                            str3 = str6;
                            segmentFactory2 = segmentFactory3;
                            i3 = i6;
                            fVar = fVar2;
                            i4 = size2;
                            i5 = i7;
                            list = arrayList2;
                        }
                        i7 = i5 + 1;
                        segmentFactory3 = segmentFactory2;
                        fVar2 = fVar;
                        size2 = i4;
                        arrayList2 = list;
                        i6 = i3;
                        str6 = str3;
                        size = size;
                    }
                    String str8 = str6;
                    i = size;
                    segmentFactory = segmentFactory3;
                    f.f fVar5 = fVar2;
                    i2 = i6;
                    f.f fVar6 = new f.f(((f.g) fVar5).a, fVarGetSegment, fVar5.l, ((f.g) fVar5).c, ((f.g) fVar5).d, ((f.g) fVar5).e, ((f.g) fVar5).f, str8, ((f.g) fVar5).h, ((f.g) fVar5).i, ((f.g) fVar5).j, ((f.g) fVar5).k, arrayList2);
                    str2 = str8;
                    arrayList.add(fVar6);
                } else {
                    str2 = str6;
                    i = size;
                    segmentFactory = segmentFactory3;
                    i2 = i6;
                }
                i6 = i2 + 1;
                size = i;
                segmentFactory3 = segmentFactory;
                str6 = str2;
            }
            String str9 = str6;
            SegmentFactory segmentFactory4 = segmentFactory3;
            List list4 = ((f) iVarI).s;
            int size3 = list4 != null ? list4.size() : 0;
            List arrayList3 = size3 > 0 ? new ArrayList() : ((f) iVarI).s;
            int i8 = 0;
            while (i8 < size3) {
                f.d dVar2 = (f.d) ((f) iVarI).s.get(i8);
                if (dVar2 != null) {
                    f.f fVar7 = ((f.g) dVar2).b;
                    str = str9;
                    arrayList3.add(new f.d(((f.g) dVar2).a, fVar7 != null ? segmentFactory4.GetSegment(fVar7, str9) : null, ((f.g) dVar2).c, ((f.g) dVar2).d, ((f.g) dVar2).e, ((f.g) dVar2).f, str, ((f.g) dVar2).h, ((f.g) dVar2).i, ((f.g) dVar2).j, ((f.g) dVar2).k, dVar2.l, dVar2.m));
                } else {
                    str = str9;
                }
                i8++;
                size3 = size3;
                str9 = str;
                segmentFactory4 = segmentFactory4;
            }
            Constructor<?>[] declaredConstructors = f.class.getDeclaredConstructors();
            if (declaredConstructors.length == 1) {
                try {
                    obj = f.class.getDeclaredField("interstitials").get(iVarI);
                } catch (Exception e) {
                    AVPLog.Debug("Failed to find interstitials field, error: {0}", e.toString());
                    obj = null;
                }
                try {
                    if (obj != null) {
                        objNewInstance = declaredConstructors[0].newInstance(Integer.valueOf(((f) iVarI).d), iVarI.a, iVarI.b, Long.valueOf(((f) iVarI).e), Boolean.valueOf(((f) iVarI).g), Long.valueOf(((f) iVarI).h), Boolean.valueOf(((f) iVarI).i), Integer.valueOf(((f) iVarI).j), Long.valueOf(((f) iVarI).k), Integer.valueOf(((f) iVarI).l), Long.valueOf(((f) iVarI).m), Long.valueOf(((f) iVarI).n), Boolean.valueOf(iVarI.c), Boolean.valueOf(((f) iVarI).o), Boolean.valueOf(((f) iVarI).p), ((f) iVarI).q, arrayList, arrayList3, ((f) iVarI).v, ((f) iVarI).t, obj);
                    } else {
                        objNewInstance = declaredConstructors[0].newInstance(Integer.valueOf(((f) iVarI).d), iVarI.a, iVarI.b, Long.valueOf(((f) iVarI).e), Boolean.valueOf(((f) iVarI).g), Long.valueOf(((f) iVarI).h), Boolean.valueOf(((f) iVarI).i), Integer.valueOf(((f) iVarI).j), Long.valueOf(((f) iVarI).k), Integer.valueOf(((f) iVarI).l), Long.valueOf(((f) iVarI).m), Long.valueOf(((f) iVarI).n), Boolean.valueOf(iVarI.c), Boolean.valueOf(((f) iVarI).o), Boolean.valueOf(((f) iVarI).p), ((f) iVarI).q, arrayList, arrayList3, ((f) iVarI).v, ((f) iVarI).t);
                    }
                    return (f) objNewInstance;
                } catch (Exception e2) {
                    AVPLog.Error("Failed to instantiate new HlsMediaPlaylist, error: {0}", e2.toString());
                    return iVarI;
                }
            }
            AVPLog.Error("More constructor than expected for HlsMediaPlaylist", new Object[0]);
        }
        return iVarI;
    }
}
