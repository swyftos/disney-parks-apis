package p032kotlin.collections;

import Ka.l;
import Na.d;
import Pa.e;
import Pa.f;
import Ta.j;
import Ua.s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.q;
import p079za.w;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Collections.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a(\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001aF\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\n\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001d\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0013\u0010\u000f\u001a\u001f\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u0014\u0010\u0012\u001a'\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016\u001a%\u0010\u0017\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a%\u0010\u0019\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001d\u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001b\u0010\u000f\u001a\u001d\u0010\u001c\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u001c\u0010\u0012\u001a\u001f\u0010\u001d\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001d\u0010\u000f\u001a\u001f\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u001e\u0010\u0012\u001a'\u0010\"\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#\u001a\u001d\u0010$\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b$\u0010\u000f\u001a\u001d\u0010%\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b%\u0010\u0012\u001a\u001f\u0010&\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b&\u0010\u000f\u001a\u001f\u0010'\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b'\u0010\u0012\u001a+\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010(\u001a\u00020\u0006¢\u0006\u0004\b)\u0010*\u001a+\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010(\u001a\u00020\u0006¢\u0006\u0004\b+\u0010,\u001a=\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\nH\u0086\bø\u0001\u0000¢\u0006\u0004\b.\u0010/\u001a)\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\b\b\u0000\u0010\u0000*\u000200*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001¢\u0006\u0004\b1\u00102\u001a=\u00106\u001a\u00028\u0000\"\u0010\b\u0000\u00104*\n\u0012\u0006\b\u0000\u0012\u00028\u000103\"\b\b\u0001\u0010\u0000*\u000200*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00012\u0006\u00105\u001a\u00028\u0000¢\u0006\u0004\b6\u00107\u001a+\u0010:\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;\u001a+\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010(\u001a\u00020\u0006¢\u0006\u0004\b<\u0010*\u001a+\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010(\u001a\u00020\u0006¢\u0006\u0004\b=\u0010,\u001a#\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b>\u00102\u001a-\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000?*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b@\u00102\u001a?\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001a\u0010C\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Aj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`B¢\u0006\u0004\bD\u0010E\u001a\u0017\u0010G\u001a\u00020F*\b\u0012\u0004\u0012\u00020\u00030\u001f¢\u0006\u0004\bG\u0010H\u001a\u0017\u0010J\u001a\u00020I*\b\u0012\u0004\u0012\u00020\u00060\u001f¢\u0006\u0004\bJ\u0010K\u001a7\u0010L\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u00104*\n\u0012\u0006\b\u0000\u0012\u00028\u000003*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u00105\u001a\u00028\u0001¢\u0006\u0004\bL\u00107\u001a-\u0010O\u001a\u0012\u0012\u0004\u0012\u00028\u00000Mj\b\u0012\u0004\u0012\u00028\u0000`N\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bO\u0010P\u001a#\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bQ\u00102\u001a#\u0010S\u001a\b\u0012\u0004\u0012\u00028\u00000R\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bS\u00102\u001a#\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000R\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\u0004\bT\u0010U\u001a#\u0010W\u001a\b\u0012\u0004\u0012\u00028\u00000V\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bW\u0010X\u001aC\u0010[\u001a\b\u0012\u0004\u0012\u00028\u00010\u0010\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010Y*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010Z\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nH\u0086\bø\u0001\u0000¢\u0006\u0004\b[\u0010/\u001a)\u0010]\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\\0\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b]\u0010^\u001a#\u0010_\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b_\u00102\u001a4\u0010a\u001a\b\u0012\u0004\u0012\u00028\u00000V\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010`\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0004¢\u0006\u0004\ba\u0010b\u001a4\u0010c\u001a\b\u0012\u0004\u0012\u00028\u00000V\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010`\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0004¢\u0006\u0004\bc\u0010b\u001a#\u0010e\u001a\b\u0012\u0004\u0012\u00028\u00000d\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\be\u0010X\u001a4\u0010f\u001a\b\u0012\u0004\u0012\u00028\u00000V\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010`\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0004¢\u0006\u0004\bf\u0010b\u001a7\u0010g\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\nH\u0086\bø\u0001\u0000¢\u0006\u0004\bg\u0010h\u001a\u001d\u0010i\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bi\u0010j\u001a\u001d\u0010k\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bk\u0010l\u001a\u001b\u0010n\u001a\u0004\u0018\u00010m*\b\u0012\u0004\u0012\u00020m0\u0001H\u0007¢\u0006\u0004\bn\u0010o\u001a+\u0010p\u001a\u0004\u0018\u00018\u0000\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000?*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\bp\u0010q\u001a\u001b\u0010r\u001a\u0004\u0018\u00010m*\b\u0012\u0004\u0012\u00020m0\u0001H\u0007¢\u0006\u0004\br\u0010o\u001a+\u0010s\u001a\u0004\u0018\u00018\u0000\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000?*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\bs\u0010q\u001a.\u0010t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\bt\u0010u\u001a4\u0010w\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010v\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\bw\u0010x\u001a.\u0010y\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\by\u0010u\u001a.\u0010z\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\bz\u0010{\u001a4\u0010|\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010v\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\b|\u0010x\u001a4\u0010}\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001f2\f\u0010v\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\b}\u0010~\u001aH\u0010\u0080\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u007f0\u0010\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010Y*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010`\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001H\u0086\u0004¢\u0006\u0005\b\u0080\u0001\u0010x\u001a\u008e\u0001\u0010\u008b\u0001\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u000f\b\u0001\u0010\u0083\u0001*\b0\u0081\u0001j\u0003`\u0082\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0007\u0010\u0084\u0001\u001a\u00028\u00012\n\b\u0002\u0010\u0086\u0001\u001a\u00030\u0085\u00012\n\b\u0002\u0010\u0087\u0001\u001a\u00030\u0085\u00012\n\b\u0002\u0010\u0088\u0001\u001a\u00030\u0085\u00012\t\b\u0002\u0010\u0089\u0001\u001a\u00020\u00062\n\b\u0002\u0010\u008a\u0001\u001a\u00030\u0085\u00012\u0017\b\u0002\u0010Z\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010\n¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001\u001au\u0010\u008e\u0001\u001a\u00030\u008d\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\b\u0002\u0010\u0086\u0001\u001a\u00030\u0085\u00012\n\b\u0002\u0010\u0087\u0001\u001a\u00030\u0085\u00012\n\b\u0002\u0010\u0088\u0001\u001a\u00030\u0085\u00012\t\b\u0002\u0010\u0089\u0001\u001a\u00020\u00062\n\b\u0002\u0010\u008a\u0001\u001a\u00030\u0085\u00012\u0017\b\u0002\u0010Z\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010\n¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a'\u0010\u0091\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0090\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u001b\u0010\u0093\u0001\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00060\u0001H\u0007¢\u0006\u0005\b\u0093\u0001\u0010l\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0094\u0001"}, d2 = {"T", "", "element", "", "Z", "(Ljava/lang/Iterable;Ljava/lang/Object;)Z", "", "index", "e0", "(Ljava/lang/Iterable;I)Ljava/lang/Object;", "Lkotlin/Function1;", "defaultValue", "g0", "(Ljava/lang/Iterable;ILKa/l;)Ljava/lang/Object;", "k0", "(Ljava/lang/Iterable;)Ljava/lang/Object;", "", "l0", "(Ljava/util/List;)Ljava/lang/Object;", "m0", "n0", "o0", "(Ljava/util/List;I)Ljava/lang/Object;", "p0", "(Ljava/lang/Iterable;Ljava/lang/Object;)I", "q0", "(Ljava/util/List;Ljava/lang/Object;)I", "w0", "x0", "y0", "z0", "", "LNa/d;", "random", "L0", "(Ljava/util/Collection;LNa/d;)Ljava/lang/Object;", "N0", "O0", "P0", "Q0", "n", "c0", "(Ljava/lang/Iterable;I)Ljava/util/List;", "d0", "(Ljava/util/List;I)Ljava/util/List;", "predicate", "h0", "(Ljava/lang/Iterable;LKa/l;)Ljava/util/List;", "", "i0", "(Ljava/lang/Iterable;)Ljava/util/List;", "", "C", "destination", "j0", "(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/Collection;", "LPa/e;", "indices", "R0", "(Ljava/util/List;LPa/e;)Ljava/util/List;", "W0", "X0", "M0", "", "S0", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "T0", "(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;", "", "Y0", "(Ljava/util/Collection;)[Z", "", "b1", "(Ljava/util/Collection;)[I", "Z0", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "a1", "(Ljava/lang/Iterable;)Ljava/util/HashSet;", "c1", "", "d1", "e1", "(Ljava/util/Collection;)Ljava/util/List;", "", "g1", "(Ljava/lang/Iterable;)Ljava/util/Set;", "R", "transform", "A0", "Lkotlin/collections/H;", "i1", "(Ljava/lang/Iterable;)Ljava/lang/Iterable;", "b0", "other", "r0", "(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;", "U0", "", "f1", "h1", "W", "(Ljava/lang/Iterable;LKa/l;)Z", "X", "(Ljava/lang/Iterable;)Z", "a0", "(Ljava/lang/Iterable;)I", "", "C0", "(Ljava/lang/Iterable;)Ljava/lang/Double;", "B0", "(Ljava/lang/Iterable;)Ljava/lang/Comparable;", "E0", "D0", "G0", "(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;", "elements", "F0", "(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;", "I0", "K0", "(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;", "H0", "J0", "(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;", "Lza/q;", "k1", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "A", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "s0", "(Ljava/lang/Iterable;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;LKa/l;)Ljava/lang/Appendable;", "", "u0", "(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;LKa/l;)Ljava/lang/String;", "LTa/j;", "Y", "(Ljava/lang/Iterable;)LTa/j;", "V0", "kotlin-stdlib"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 49, xs = "kotlin/collections/CollectionsKt")
public class C extends z {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"kotlin/collections/C$a", "LTa/j;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a<T> implements j<T> {
        final /* synthetic */ Iterable a;

        public a(Iterable iterable) {
            this.a = iterable;
        }

        @Override // Ta.j
        public Iterator<T> iterator() {
            return this.a.iterator();
        }
    }

    public static <T, R> List<R> A0(Iterable<? extends T> iterable, l<? super T, ? extends R> transform) {
        C1346t.f(iterable, "<this>");
        C1346t.f(transform, "transform");
        ArrayList arrayList = new ArrayList(C1323t.v(iterable, 10));
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(transform.invoke(it.next()));
        }
        return arrayList;
    }

    public static <T extends Comparable<? super T>> T B0(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    public static Double C0(Iterable<Double> iterable) {
        C1346t.f(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, it.next().doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    public static <T extends Comparable<? super T>> T D0(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    public static Double E0(Iterable<Double> iterable) {
        C1346t.f(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, it.next().doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    public static <T> List<T> F0(Iterable<? extends T> iterable, Iterable<? extends T> elements) {
        C1346t.f(iterable, "<this>");
        C1346t.f(elements, "elements");
        Collection collectionD = C1327x.D(elements);
        if (collectionD.isEmpty()) {
            return c1(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            if (!collectionD.contains(t)) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    public static <T> List<T> G0(Iterable<? extends T> iterable, T t) {
        C1346t.f(iterable, "<this>");
        ArrayList arrayList = new ArrayList(C1323t.v(iterable, 10));
        boolean z = false;
        for (T t2 : iterable) {
            boolean z2 = true;
            if (!z && C1346t.a(t2, t)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                arrayList.add(t2);
            }
        }
        return arrayList;
    }

    public static <T> List<T> H0(Iterable<? extends T> iterable, Iterable<? extends T> elements) {
        C1346t.f(iterable, "<this>");
        C1346t.f(elements, "elements");
        if (iterable instanceof Collection) {
            return J0((Collection) iterable, elements);
        }
        ArrayList arrayList = new ArrayList();
        C1327x.B(arrayList, iterable);
        C1327x.B(arrayList, elements);
        return arrayList;
    }

    public static <T> List<T> I0(Iterable<? extends T> iterable, T t) {
        C1346t.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return K0((Collection) iterable, t);
        }
        ArrayList arrayList = new ArrayList();
        C1327x.B(arrayList, iterable);
        arrayList.add(t);
        return arrayList;
    }

    public static <T> List<T> J0(Collection<? extends T> collection, Iterable<? extends T> elements) {
        C1346t.f(collection, "<this>");
        C1346t.f(elements, "elements");
        if (!(elements instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            C1327x.B(arrayList, elements);
            return arrayList;
        }
        Collection collection2 = (Collection) elements;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static <T> List<T> K0(Collection<? extends T> collection, T t) {
        C1346t.f(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t);
        return arrayList;
    }

    public static <T> T L0(Collection<? extends T> collection, d random) {
        C1346t.f(collection, "<this>");
        C1346t.f(random, "random");
        if (collection.isEmpty()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return (T) e0(collection, random.e(collection.size()));
    }

    public static <T> List<T> M0(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return c1(iterable);
        }
        List<T> listD1 = d1(iterable);
        z.T(listD1);
        return listD1;
    }

    public static <T> T N0(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) O0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static <T> T O0(List<? extends T> list) {
        C1346t.f(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static <T> T P0(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return (T) list.get(0);
            }
            return null;
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    public static <T> T Q0(List<? extends T> list) {
        C1346t.f(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static <T> List<T> R0(List<? extends T> list, e indices) {
        C1346t.f(list, "<this>");
        C1346t.f(indices, "indices");
        return indices.isEmpty() ? C1322s.k() : c1(list.subList(indices.a().intValue(), indices.g().intValue() + 1));
    }

    public static <T extends Comparable<? super T>> List<T> S0(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List<T> listD1 = d1(iterable);
            C1326w.z(listD1);
            return listD1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return c1(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        C1317m.q((Comparable[]) array);
        return C1317m.d(array);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> List<T> T0(Iterable<? extends T> iterable, Comparator<? super T> comparator) {
        C1346t.f(iterable, "<this>");
        C1346t.f(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List<T> listD1 = d1(iterable);
            C1326w.A(listD1, comparator);
            return listD1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return c1(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        C1317m.r(array, comparator);
        return C1317m.d(array);
    }

    public static <T> Set<T> U0(Iterable<? extends T> iterable, Iterable<? extends T> other) {
        C1346t.f(iterable, "<this>");
        C1346t.f(other, "other");
        Set<T> setF1 = f1(iterable);
        C1327x.H(setF1, other);
        return setF1;
    }

    public static int V0(Iterable<Integer> iterable) {
        C1346t.f(iterable, "<this>");
        Iterator<Integer> it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().intValue();
        }
        return iIntValue;
    }

    public static <T> boolean W(Iterable<? extends T> iterable, l<? super T, Boolean> predicate) {
        C1346t.f(iterable, "<this>");
        C1346t.f(predicate, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (!predicate.invoke(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static <T> List<T> W0(Iterable<? extends T> iterable, int i) {
        C1346t.f(iterable, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C1322s.k();
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return c1(iterable);
            }
            if (i == 1) {
                return r.e(k0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator<? extends T> it = iterable.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return C1322s.r(arrayList);
    }

    public static <T> boolean X(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        return iterable instanceof Collection ? !((Collection) iterable).isEmpty() : iterable.iterator().hasNext();
    }

    public static <T> List<T> X0(List<? extends T> list, int i) {
        C1346t.f(list, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C1322s.k();
        }
        int size = list.size();
        if (i >= size) {
            return c1(list);
        }
        if (i == 1) {
            return r.e(x0(list));
        }
        ArrayList arrayList = new ArrayList(i);
        if (list instanceof RandomAccess) {
            for (int i2 = size - i; i2 < size; i2++) {
                arrayList.add(list.get(i2));
            }
        } else {
            ListIterator<? extends T> listIterator = list.listIterator(size - i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static <T> j<T> Y(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        return new a(iterable);
    }

    public static boolean[] Y0(Collection<Boolean> collection) {
        C1346t.f(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator<Boolean> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            zArr[i] = it.next().booleanValue();
            i++;
        }
        return zArr;
    }

    public static <T> boolean Z(Iterable<? extends T> iterable, T t) {
        C1346t.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(t);
        }
        return p0(iterable, t) >= 0;
    }

    public static final <T, C extends Collection<? super T>> C Z0(Iterable<? extends T> iterable, C destination) {
        C1346t.f(iterable, "<this>");
        C1346t.f(destination, "destination");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    public static <T> int a0(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        Iterator<? extends T> it = iterable.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                C1322s.t();
            }
        }
        return i;
    }

    public static <T> HashSet<T> a1(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        return (HashSet) Z0(iterable, new HashSet(O.d(C1323t.v(iterable, 12))));
    }

    public static <T> List<T> b0(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        return c1(f1(iterable));
    }

    public static int[] b1(Collection<Integer> collection) {
        C1346t.f(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        return iArr;
    }

    public static <T> List<T> c0(Iterable<? extends T> iterable, int i) {
        ArrayList arrayList;
        C1346t.f(iterable, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return c1(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i;
            if (size <= 0) {
                return C1322s.k();
            }
            if (size == 1) {
                return r.e(w0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i < size2) {
                        arrayList.add(list.get(i));
                        i++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i2 = 0;
        for (T t : iterable) {
            if (i2 >= i) {
                arrayList.add(t);
            } else {
                i2++;
            }
        }
        return C1322s.r(arrayList);
    }

    public static <T> List<T> c1(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return C1322s.r(d1(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C1322s.k();
        }
        if (size != 1) {
            return e1(collection);
        }
        return r.e(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static <T> List<T> d0(List<? extends T> list, int i) {
        C1346t.f(list, "<this>");
        if (i >= 0) {
            return W0(list, f.c(list.size() - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static final <T> List<T> d1(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        return iterable instanceof Collection ? e1((Collection) iterable) : (List) Z0(iterable, new ArrayList());
    }

    public static final <T> T e0(Iterable<? extends T> iterable, final int i) {
        C1346t.f(iterable, "<this>");
        return iterable instanceof List ? (T) ((List) iterable).get(i) : (T) g0(iterable, i, new l() { // from class: kotlin.collections.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C.f0(i, ((Integer) obj).intValue());
            }
        });
    }

    public static <T> List<T> e1(Collection<? extends T> collection) {
        C1346t.f(collection, "<this>");
        return new ArrayList(collection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object f0(int i, int i2) {
        throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + i + '.');
    }

    public static <T> Set<T> f1(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) Z0(iterable, new LinkedHashSet());
    }

    public static final <T> T g0(Iterable<? extends T> iterable, int i, l<? super Integer, ? extends T> defaultValue) {
        C1346t.f(iterable, "<this>");
        C1346t.f(defaultValue, "defaultValue");
        if (iterable instanceof List) {
            List list = (List) iterable;
            return (i < 0 || i >= list.size()) ? defaultValue.invoke(Integer.valueOf(i)) : (T) list.get(i);
        }
        if (i < 0) {
            return defaultValue.invoke(Integer.valueOf(i));
        }
        int i2 = 0;
        for (T t : iterable) {
            int i3 = i2 + 1;
            if (i == i2) {
                return t;
            }
            i2 = i3;
        }
        return defaultValue.invoke(Integer.valueOf(i));
    }

    public static <T> Set<T> g1(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return W.f((Set) Z0(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return W.d();
        }
        if (size != 1) {
            return (Set) Z0(iterable, new LinkedHashSet(O.d(collection.size())));
        }
        return V.c(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static <T> List<T> h0(Iterable<? extends T> iterable, l<? super T, Boolean> predicate) {
        C1346t.f(iterable, "<this>");
        C1346t.f(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            if (predicate.invoke(t).booleanValue()) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    public static <T> Set<T> h1(Iterable<? extends T> iterable, Iterable<? extends T> other) {
        C1346t.f(iterable, "<this>");
        C1346t.f(other, "other");
        Set<T> setF1 = f1(iterable);
        C1327x.B(setF1, other);
        return setF1;
    }

    public static <T> List<T> i0(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        return (List) j0(iterable, new ArrayList());
    }

    public static <T> Iterable<IndexedValue<T>> i1(final Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        return new I(new Ka.a() { // from class: kotlin.collections.A
            @Override // Ka.a
            public final Object invoke() {
                return C.j1(iterable);
            }
        });
    }

    public static final <C extends Collection<? super T>, T> C j0(Iterable<? extends T> iterable, C destination) {
        C1346t.f(iterable, "<this>");
        C1346t.f(destination, "destination");
        for (T t : iterable) {
            if (t != null) {
                destination.add(t);
            }
        }
        return destination;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator j1(Iterable iterable) {
        return iterable.iterator();
    }

    public static <T> T k0(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) l0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static <T, R> List<q<T, R>> k1(Iterable<? extends T> iterable, Iterable<? extends R> other) {
        C1346t.f(iterable, "<this>");
        C1346t.f(other, "other");
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends R> it2 = other.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C1323t.v(iterable, 10), C1323t.v(other, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(w.a(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static <T> T l0(List<? extends T> list) {
        C1346t.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static <T> T m0(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(0);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static <T> T n0(List<? extends T> list) {
        C1346t.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static <T> T o0(List<? extends T> list, int i) {
        C1346t.f(list, "<this>");
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    public static final <T> int p0(Iterable<? extends T> iterable, T t) {
        C1346t.f(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(t);
        }
        int i = 0;
        for (T t2 : iterable) {
            if (i < 0) {
                C1322s.u();
            }
            if (C1346t.a(t, t2)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static <T> int q0(List<? extends T> list, T t) {
        C1346t.f(list, "<this>");
        return list.indexOf(t);
    }

    public static <T> Set<T> r0(Iterable<? extends T> iterable, Iterable<? extends T> other) {
        C1346t.f(iterable, "<this>");
        C1346t.f(other, "other");
        Set<T> setF1 = f1(iterable);
        C1327x.L(setF1, other);
        return setF1;
    }

    public static final <T, A extends Appendable> A s0(Iterable<? extends T> iterable, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i, CharSequence truncated, l<? super T, ? extends CharSequence> lVar) throws IOException {
        C1346t.f(iterable, "<this>");
        C1346t.f(buffer, "buffer");
        C1346t.f(separator, "separator");
        C1346t.f(prefix, "prefix");
        C1346t.f(postfix, "postfix");
        C1346t.f(truncated, "truncated");
        buffer.append(prefix);
        int i2 = 0;
        for (T t : iterable) {
            i2++;
            if (i2 > 1) {
                buffer.append(separator);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            s.a(buffer, t, lVar);
        }
        if (i >= 0 && i2 > i) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final <T> String u0(Iterable<? extends T> iterable, CharSequence separator, CharSequence prefix, CharSequence postfix, int i, CharSequence truncated, l<? super T, ? extends CharSequence> lVar) {
        C1346t.f(iterable, "<this>");
        C1346t.f(separator, "separator");
        C1346t.f(prefix, "prefix");
        C1346t.f(postfix, "postfix");
        C1346t.f(truncated, "truncated");
        return ((StringBuilder) s0(iterable, new StringBuilder(), separator, prefix, postfix, i, truncated, lVar)).toString();
    }

    public static /* synthetic */ String v0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, l lVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i2 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i2 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i2 & 32) != 0) {
            lVar = null;
        }
        CharSequence charSequence5 = charSequence4;
        l lVar2 = lVar;
        return u0(iterable, charSequence, charSequence2, charSequence3, i, charSequence5, lVar2);
    }

    public static <T> T w0(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) x0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static <T> T x0(List<? extends T> list) {
        C1346t.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(C1322s.m(list));
    }

    public static <T> T y0(Iterable<? extends T> iterable) {
        C1346t.f(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(list.size() - 1);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static <T> T z0(List<? extends T> list) {
        C1346t.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }
}
