package kotlin;

import Ka.a;
import ab.p;
import ab.x;
import ab.z;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.p005lifecycle.AbstractC0862h;
import androidx.p005lifecycle.InterfaceC0865k;
import androidx.p005lifecycle.InterfaceC0866l;
import androidx.p005lifecycle.InterfaceC0867m;
import androidx.view.B;
import androidx.view.OnBackPressedDispatcher;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.q;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.M;
import kotlin.jvm.internal.V;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.v;
import za.G;
import za.w;

/* JADX INFO: compiled from: NavController.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000À\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0016\u0018\u0000 ø\u00012\u00020\u0001:\u0006\u0089\u0001\u008e\u0001\u0092\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJS\u0010\u0016\u001a\u00020\t*\n\u0012\u0006\b\u0001\u0012\u00020\r0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JA\u0010\u001b\u001a\u00020\t*\n\u0012\u0006\b\u0001\u0012\u00020\r0\f2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010 \u001a\u00020\u00192\b\b\u0001\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b \u0010!J1\u0010%\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u00192\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\u00192\b\b\u0001\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0019H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0019H\u0002¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\u0019H\u0002¢\u0006\u0004\b,\u0010*J\u0019\u0010/\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010-H\u0003¢\u0006\u0004\b/\u00100J\u0019\u00104\u001a\u0004\u0018\u0001032\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u0004\u0018\u00010\r*\u00020\r2\b\b\u0001\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b6\u00107J5\u0010:\u001a\u00020\t2\u0006\u00108\u001a\u00020\r2\b\u00109\u001a\u0004\u0018\u00010-2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b:\u0010;J5\u0010=\u001a\u00020\u00192\u0006\u0010<\u001a\u00020\u001d2\b\u00109\u001a\u0004\u0018\u00010-2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b=\u0010>J%\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"H\u0002¢\u0006\u0004\b@\u0010AJ9\u0010E\u001a\u00020\t2\u0006\u00108\u001a\u00020\r2\b\u0010B\u001a\u0004\u0018\u00010-2\u0006\u0010C\u001a\u00020\u00062\u000e\b\u0002\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\tH\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010I\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020\t2\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0019H\u0017¢\u0006\u0004\bO\u0010*J!\u0010P\u001a\u00020\u00192\b\b\u0001\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0019H\u0017¢\u0006\u0004\bP\u0010QJ)\u0010R\u001a\u00020\u00192\b\b\u0001\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\bR\u0010!J%\u0010U\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00062\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\t0SH\u0000¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0019H\u0017¢\u0006\u0004\bW\u0010*J\u000f\u0010X\u001a\u00020\tH\u0000¢\u0006\u0004\bX\u0010HJ\u0015\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0000¢\u0006\u0004\bY\u0010ZJ\u0019\u0010\\\u001a\u00020\t2\b\b\u0001\u0010[\u001a\u00020\u001dH\u0017¢\u0006\u0004\b\\\u0010]J#\u0010^\u001a\u00020\t2\b\b\u0001\u0010[\u001a\u00020\u001d2\b\u0010.\u001a\u0004\u0018\u00010-H\u0017¢\u0006\u0004\b^\u0010_J!\u0010b\u001a\u00020\t2\u0006\u0010a\u001a\u00020`2\b\u0010.\u001a\u0004\u0018\u00010-H\u0017¢\u0006\u0004\bb\u0010cJ\u0019\u0010f\u001a\u00020\u00192\b\u0010e\u001a\u0004\u0018\u00010dH\u0017¢\u0006\u0004\bf\u0010gJ\u001b\u0010h\u001a\u0004\u0018\u00010\r2\b\b\u0001\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\bh\u0010iJ\u0019\u0010k\u001a\u00020\t2\b\b\u0001\u0010j\u001a\u00020\u001dH\u0017¢\u0006\u0004\bk\u0010]J#\u0010l\u001a\u00020\t2\b\b\u0001\u0010j\u001a\u00020\u001d2\b\u00109\u001a\u0004\u0018\u00010-H\u0017¢\u0006\u0004\bl\u0010_J-\u0010m\u001a\u00020\t2\b\b\u0001\u0010j\u001a\u00020\u001d2\b\u00109\u001a\u0004\u0018\u00010-2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\bm\u0010nJ7\u0010o\u001a\u00020\t2\b\b\u0001\u0010j\u001a\u00020\u001d2\b\u00109\u001a\u0004\u0018\u00010-2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0017¢\u0006\u0004\bo\u0010pJ\u000f\u0010r\u001a\u00020qH\u0016¢\u0006\u0004\br\u0010sJ\u0011\u0010t\u001a\u0004\u0018\u00010-H\u0017¢\u0006\u0004\bt\u0010uJ\u0019\u0010w\u001a\u00020\t2\b\u0010v\u001a\u0004\u0018\u00010-H\u0017¢\u0006\u0004\bw\u00100J\u0017\u0010z\u001a\u00020\t2\u0006\u0010y\u001a\u00020xH\u0017¢\u0006\u0004\bz\u0010{J\u0017\u0010~\u001a\u00020\t2\u0006\u0010}\u001a\u00020|H\u0017¢\u0006\u0004\b~\u0010\u007fJ\u001b\u0010\u0081\u0001\u001a\u00020\t2\u0007\u0010\u0080\u0001\u001a\u00020\u0019H\u0017¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001c\u0010\u0085\u0001\u001a\u00020\t2\b\u0010\u0084\u0001\u001a\u00030\u0083\u0001H\u0017¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001c\u0010\u0087\u0001\u001a\u00020\u00062\b\b\u0001\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001b\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001c\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001b\u0010\u0097\u0001\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001b\u0010\u009a\u0001\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R#\u0010\u009f\u0001\u001a\f\u0012\u0005\u0012\u00030\u009c\u0001\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0019\u0010¢\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R%\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\"8WX\u0096\u0004¢\u0006\u0010\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001R$\u0010«\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000e0¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R)\u0010±\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000e0¬\u00018\u0006¢\u0006\u0010\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001R$\u0010µ\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R%\u0010¸\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030¶\u00010²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010´\u0001R&\u0010º\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u0001030²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010´\u0001R)\u0010»\u0001\u001a\u0015\u0012\u0004\u0012\u000203\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0²\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bE\u0010´\u0001R\u001b\u0010¾\u0001\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001a\u0010À\u0001\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bM\u0010¿\u0001R\u001b\u0010Ã\u0001\u001a\u0005\u0018\u00010Á\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b'\u0010Â\u0001R\u001d\u0010Æ\u0001\u001a\t\u0012\u0004\u0012\u00020K0Ä\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\br\u0010Å\u0001R)\u0010Í\u0001\u001a\u00030Ç\u00018@@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b,\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001R\u0018\u0010Ð\u0001\u001a\u00030Î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010Ï\u0001R\u0017\u0010Ó\u0001\u001a\u00030Ñ\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bh\u0010Ò\u0001R\u0018\u0010Ô\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b6\u0010¡\u0001R\u0019\u0010×\u0001\u001a\u00030Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b4\u0010Ö\u0001R1\u0010Ù\u0001\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\u0012\t\u0012\u00070Ø\u0001R\u00020\u00000²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010´\u0001R'\u0010Û\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010Ú\u0001R'\u0010Ü\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010Ú\u0001R$\u0010Þ\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00190²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010´\u0001R\u0018\u0010à\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bß\u0001\u0010@R\u001e\u0010ä\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060á\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R!\u0010é\u0001\u001a\u00030\u0091\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bå\u0001\u0010æ\u0001\u001a\u0006\bç\u0001\u0010è\u0001R\u001e\u0010ì\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060ê\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010ë\u0001R#\u0010ñ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060í\u00018\u0006¢\u0006\u0010\n\u0006\bç\u0001\u0010î\u0001\u001a\u0006\bï\u0001\u0010ð\u0001R\u0017\u0010ó\u0001\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\b\u001a\u0006\bâ\u0001\u0010ò\u0001R(\u0010a\u001a\u00020`2\u0006\u0010a\u001a\u00020`8W@WX\u0096\u000e¢\u0006\u0010\u001a\u0006\bå\u0001\u0010ô\u0001\"\u0006\bõ\u0001\u0010ö\u0001R,\u0010÷\u0001\u001a\u00030Õ\u00012\b\u0010÷\u0001\u001a\u00030Õ\u00018V@WX\u0096\u000e¢\u0006\u0010\u001a\u0006\bø\u0001\u0010ù\u0001\"\u0006\bú\u0001\u0010û\u0001R\u0019\u0010ý\u0001\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\b\u001a\u0006\bß\u0001\u0010ü\u0001R\u0019\u0010ÿ\u0001\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\b\u001a\u0006\bÝ\u0001\u0010þ\u0001¨\u0006\u0080\u0002"}, d2 = {"LO1/m;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "LO1/j;", "child", "parent", "Lza/G;", "K", "(LO1/j;LO1/j;)V", "LO1/C;", "LO1/r;", "", "entries", "LO1/w;", "navOptions", "LO1/C$a;", "navigatorExtras", "Lkotlin/Function1;", "handler", "Q", "(LO1/C;Ljava/util/List;LO1/w;LO1/C$a;LKa/l;)V", "popUpTo", "", "saveState", "X", "(LO1/C;LO1/j;ZLKa/l;)V", "", "destinationId", "inclusive", "Y", "(IZZ)Z", "Lkotlin/collections/i;", "LO1/k;", "savedState", "a0", "(LO1/j;ZLkotlin/collections/i;)V", "q", "(I)Z", "m0", "()Z", "n0", "s", "Landroid/os/Bundle;", "startDestinationArgs", "S", "(Landroid/os/Bundle;)V", "", "deepLink", "", "w", "([I)Ljava/lang/String;", "v", "(LO1/r;I)LO1/r;", "node", "args", "P", "(LO1/r;Landroid/os/Bundle;LO1/w;LO1/C$a;)V", "id", "e0", "(ILandroid/os/Bundle;LO1/w;LO1/C$a;)Z", "backStackState", "I", "(Lkotlin/collections/i;)Ljava/util/List;", "finalArgs", "backStackEntry", "restoredEntries", "n", "(LO1/r;Landroid/os/Bundle;LO1/j;Ljava/util/List;)V", "q0", "()V", "o0", "(LO1/j;)LO1/j;", "LO1/m$c;", "listener", "p", "(LO1/m$c;)V", "T", "U", "(IZ)Z", "V", "Lkotlin/Function0;", "onComplete", "W", "(LO1/j;LKa/a;)V", "R", "p0", "c0", "()Ljava/util/List;", "graphResId", "g0", "(I)V", "h0", "(ILandroid/os/Bundle;)V", "LO1/s;", "graph", "i0", "(LO1/s;Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "H", "(Landroid/content/Intent;)Z", "u", "(I)LO1/r;", "resId", "L", "M", "N", "(ILandroid/os/Bundle;LO1/w;)V", "O", "(ILandroid/os/Bundle;LO1/w;LO1/C$a;)V", "LO1/p;", "r", "()LO1/p;", "f0", "()Landroid/os/Bundle;", "navState", "d0", "Landroidx/lifecycle/m;", "owner", "j0", "(Landroidx/lifecycle/m;)V", "Landroidx/activity/OnBackPressedDispatcher;", "dispatcher", "k0", "(Landroidx/activity/OnBackPressedDispatcher;)V", "enabled", "t", "(Z)V", "Landroidx/lifecycle/M;", "viewModelStore", "l0", "(Landroidx/lifecycle/M;)V", "y", "(I)LO1/j;", "a", "Landroid/content/Context;", "z", "()Landroid/content/Context;", "Landroid/app/Activity;", "b", "Landroid/app/Activity;", "activity", "LO1/v;", "c", "LO1/v;", "inflater", "d", "LO1/s;", "_graph", "e", "Landroid/os/Bundle;", "navigatorStateToRestore", "", "Landroid/os/Parcelable;", "f", "[Landroid/os/Parcelable;", "backStackToRestore", "g", "Z", "deepLinkHandled", "h", "Lkotlin/collections/i;", "x", "()Lkotlin/collections/i;", "backQueue", "Lab/p;", "i", "Lab/p;", "_visibleEntries", "Lab/x;", "j", "Lab/x;", "getVisibleEntries", "()Lab/x;", "visibleEntries", "", "k", "Ljava/util/Map;", "childToParentEntries", "Ljava/util/concurrent/atomic/AtomicInteger;", "l", "parentToChildCount", "m", "backStackMap", "backStackStates", "o", "Landroidx/lifecycle/m;", "lifecycleOwner", "Landroidx/activity/OnBackPressedDispatcher;", "onBackPressedDispatcher", "LO1/n;", "LO1/n;", "viewModel", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onDestinationChangedListeners", "Landroidx/lifecycle/h$b;", "Landroidx/lifecycle/h$b;", "E", "()Landroidx/lifecycle/h$b;", "setHostLifecycleState$navigation_runtime_release", "(Landroidx/lifecycle/h$b;)V", "hostLifecycleState", "Landroidx/lifecycle/l;", "Landroidx/lifecycle/l;", "lifecycleObserver", "Landroidx/activity/B;", "Landroidx/activity/B;", "onBackPressedCallback", "enableOnBackPressedCallback", "LO1/D;", "LO1/D;", "_navigatorProvider", "LO1/m$b;", "navigatorState", "LKa/l;", "addToBackStackHandler", "popFromBackStackHandler", "A", "entrySavedState", "B", "dispatchReentrantCount", "", "C", "Ljava/util/List;", "backStackEntriesToDispatch", "D", "Lza/k;", "F", "()LO1/v;", "navInflater", "Lab/o;", "Lab/o;", "_currentBackStackEntryFlow", "Lab/d;", "Lab/d;", "getCurrentBackStackEntryFlow", "()Lab/d;", "currentBackStackEntryFlow", "()I", "destinationCountOnBackStack", "()LO1/s;", "setGraph", "(LO1/s;)V", "navigatorProvider", "G", "()LO1/D;", "setNavigatorProvider", "(LO1/D;)V", "()LO1/r;", "currentDestination", "()LO1/j;", "currentBackStackEntry", "navigation-runtime_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public class m {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static boolean f3406H = true;

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final Map<kotlin.j, Boolean> entrySavedState;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private int dispatchReentrantCount;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final List<kotlin.j> backStackEntriesToDispatch;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final za.k navInflater;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final ab.o<kotlin.j> _currentBackStackEntryFlow;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final ab.d<kotlin.j> currentBackStackEntryFlow;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Activity activity;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private v inflater;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private s _graph;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Bundle navigatorStateToRestore;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Parcelable[] backStackToRestore;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean deepLinkHandled;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final kotlin.collections.i<kotlin.j> backQueue;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final p<List<kotlin.j>> _visibleEntries;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final x<List<kotlin.j>> visibleEntries;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Map<kotlin.j, kotlin.j> childToParentEntries;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final Map<kotlin.j, AtomicInteger> parentToChildCount;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final Map<Integer, String> backStackMap;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final Map<String, kotlin.collections.i<kotlin.k>> backStackStates;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private InterfaceC0867m lifecycleOwner;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private OnBackPressedDispatcher onBackPressedDispatcher;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private kotlin.n viewModel;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final CopyOnWriteArrayList<c> onDestinationChangedListeners;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private AbstractC0862h.b hostLifecycleState;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC0866l lifecycleObserver;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final B onBackPressedCallback;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean enableOnBackPressedCallback;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private D _navigatorProvider;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final Map<C<? extends r>, b> navigatorState;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super kotlin.j, G> addToBackStackHandler;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super kotlin.j, G> popFromBackStackHandler;

    /* JADX INFO: compiled from: NavController.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ!\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u000bR\u001f\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"LO1/m$b;", "LO1/E;", "LO1/C;", "LO1/r;", "navigator", "<init>", "(LO1/m;LO1/C;)V", "LO1/j;", "backStackEntry", "Lza/G;", "h", "(LO1/j;)V", "k", "destination", "Landroid/os/Bundle;", "arguments", "a", "(LO1/r;Landroid/os/Bundle;)LO1/j;", "popUpTo", "", "saveState", "g", "(LO1/j;Z)V", "entry", "e", "LO1/C;", "getNavigator", "()LO1/C;", "navigation-runtime_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    private final class b extends E {

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final C<? extends r> navigator;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ m f3440h;

        /* JADX INFO: renamed from: O1.m$b$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: NavController.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "a", "()V"}, k = 3, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0})
        static final class G extends v implements a<za.G> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlin.j f3442b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f3443c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            G(kotlin.j jVar, boolean z4) {
                super(0);
                this.f3442b = jVar;
                this.f3443c = z4;
            }

            public final void a() {
                b.super.g(this.f3442b, this.f3443c);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return za.G.a;
            }
        }

        public b(m mVar, C<? extends r> c5) {
            t.f(c5, "navigator");
            this.f3440h = mVar;
            this.navigator = c5;
        }

        @Override // kotlin.E
        public kotlin.j a(r destination, Bundle arguments) {
            t.f(destination, "destination");
            return kotlin.j.Companion.b(kotlin.j.INSTANCE, this.f3440h.getContext(), destination, arguments, this.f3440h.E(), this.f3440h.viewModel, null, null, 96, null);
        }

        @Override // kotlin.E
        public void e(kotlin.j entry) {
            kotlin.n nVar;
            t.f(entry, "entry");
            boolean zA = t.a(this.f3440h.entrySavedState.get(entry), Boolean.TRUE);
            super.e(entry);
            this.f3440h.entrySavedState.remove(entry);
            if (this.f3440h.x().contains(entry)) {
                if (getIsNavigating()) {
                    return;
                }
                this.f3440h.p0();
                this.f3440h._visibleEntries.a(this.f3440h.c0());
                return;
            }
            this.f3440h.o0(entry);
            if (entry.getLifecycle().getState().b(AbstractC0862h.b.CREATED)) {
                entry.l(AbstractC0862h.b.DESTROYED);
            }
            kotlin.collections.i<kotlin.j> iVarX = this.f3440h.x();
            if (iVarX == null || !iVarX.isEmpty()) {
                Iterator it = iVarX.iterator();
                while (it.hasNext()) {
                    if (t.a(((kotlin.j) it.next()).getId(), entry.getId())) {
                    }
                }
                if (!zA && (nVar = this.f3440h.viewModel) != null) {
                    nVar.x(entry.getId());
                }
            } else if (!zA) {
                nVar.x(entry.getId());
            }
            this.f3440h.p0();
            this.f3440h._visibleEntries.a(this.f3440h.c0());
        }

        @Override // kotlin.E
        public void g(kotlin.j popUpTo, boolean saveState) {
            t.f(popUpTo, "popUpTo");
            C cD = this.f3440h._navigatorProvider.d(popUpTo.getDestination().getNavigatorName());
            if (!t.a(cD, this.navigator)) {
                Object obj = this.f3440h.navigatorState.get(cD);
                t.c(obj);
                ((b) obj).g(popUpTo, saveState);
            } else {
                Ka.l lVar = this.f3440h.popFromBackStackHandler;
                if (lVar == null) {
                    this.f3440h.W(popUpTo, new G(popUpTo, saveState));
                } else {
                    lVar.invoke(popUpTo);
                    super.g(popUpTo, saveState);
                }
            }
        }

        @Override // kotlin.E
        public void h(kotlin.j backStackEntry) {
            t.f(backStackEntry, "backStackEntry");
            C cD = this.f3440h._navigatorProvider.d(backStackEntry.getDestination().getNavigatorName());
            if (!t.a(cD, this.navigator)) {
                Object obj = this.f3440h.navigatorState.get(cD);
                if (obj != null) {
                    ((b) obj).h(backStackEntry);
                    return;
                }
                throw new IllegalStateException(("NavigatorBackStack for " + backStackEntry.getDestination().getNavigatorName() + " should already be created").toString());
            }
            Ka.l lVar = this.f3440h.addToBackStackHandler;
            if (lVar != null) {
                lVar.invoke(backStackEntry);
                k(backStackEntry);
                return;
            }
            Log.i("NavController", "Ignoring add of destination " + backStackEntry.getDestination() + " outside of the call to navigate(). ");
        }

        public final void k(kotlin.j backStackEntry) {
            t.f(backStackEntry, "backStackEntry");
            super.h(backStackEntry);
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LO1/m$c;", "", "LO1/m;", "controller", "LO1/r;", "destination", "Landroid/os/Bundle;", "arguments", "Lza/G;", "a", "(LO1/m;LO1/r;Landroid/os/Bundle;)V", "navigation-runtime_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public interface c {
        void a(m controller, r destination, Bundle arguments);
    }

    /* JADX INFO: compiled from: NavController.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/content/Context;", "it", "a", "(Landroid/content/Context;)Landroid/content/Context;"}, k = 3, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class d extends v implements Ka.l<Context, Context> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f3444a = new d();

        d() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Context invoke(Context context) {
            t.f(context, "it");
            if (context instanceof ContextWrapper) {
                return ((ContextWrapper) context).getBaseContext();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LO1/x;", "Lza/G;", "a", "(LO1/x;)V"}, k = 3, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class e extends v implements Ka.l<x, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f3445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f3446b;

        /* JADX INFO: compiled from: NavController.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LO1/c;", "Lza/G;", "a", "(LO1/c;)V"}, k = 3, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0})
        static final class a extends v implements Ka.l<C0584c, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f3447a = new a();

            a() {
                super(1);
            }

            public final void a(C0584c c0584c) {
                t.f(c0584c, "$this$anim");
                c0584c.e(0);
                c0584c.f(0);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((C0584c) obj);
                return G.a;
            }
        }

        /* JADX INFO: compiled from: NavController.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LO1/F;", "Lza/G;", "a", "(LO1/F;)V"}, k = 3, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0})
        static final class b extends v implements Ka.l<F, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f3448a = new b();

            b() {
                super(1);
            }

            public final void a(F f5) {
                t.f(f5, "$this$popUpTo");
                f5.c(true);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((F) obj);
                return G.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(r rVar, m mVar) {
            super(1);
            this.f3445a = rVar;
            this.f3446b = mVar;
        }

        public final void a(x xVar) {
            t.f(xVar, "$this$navOptions");
            xVar.a(a.f3447a);
            r rVar = this.f3445a;
            if (rVar instanceof s) {
                Ta.j<r> jVarC = r.INSTANCE.c(rVar);
                m mVar = this.f3446b;
                for (r rVar2 : jVarC) {
                    r rVarB = mVar.B();
                    if (t.a(rVar2, rVarB != null ? rVarB.getParent() : null)) {
                        return;
                    }
                }
                if (m.f3406H) {
                    xVar.c(s.INSTANCE.a(this.f3446b.D()).getId(), b.f3448a);
                }
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((x) obj);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LO1/v;", "a", "()LO1/v;"}, k = 3, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class f extends v implements a<v> {
        f() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final v invoke() {
            v vVar = m.this.inflater;
            return vVar == null ? new v(m.this.getContext(), m.this._navigatorProvider) : vVar;
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO1/j;", "it", "Lza/G;", "a", "(LO1/j;)V"}, k = 3, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class g extends v implements Ka.l<kotlin.j, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ K f3450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f3451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r f3452c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Bundle f3453d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(K k5, m mVar, r rVar, Bundle bundle) {
            super(1);
            this.f3450a = k5;
            this.f3451b = mVar;
            this.f3452c = rVar;
            this.f3453d = bundle;
        }

        public final void a(kotlin.j jVar) {
            t.f(jVar, "it");
            this.f3450a.a = true;
            m.o(this.f3451b, this.f3452c, this.f3453d, jVar, null, 8, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((kotlin.j) obj);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"O1/m$h", "Landroidx/activity/B;", "Lza/G;", "handleOnBackPressed", "()V", "navigation-runtime_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class h extends B {
        h() {
            super(false);
        }

        @Override // androidx.view.B
        public void handleOnBackPressed() {
            m.this.T();
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO1/j;", "entry", "Lza/G;", "a", "(LO1/j;)V"}, k = 3, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class i extends v implements Ka.l<kotlin.j, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ K f3455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ K f3456b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f3457c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f3458d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ kotlin.collections.i<kotlin.k> f3459e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(K k5, K k6, m mVar, boolean z4, kotlin.collections.i<kotlin.k> iVar) {
            super(1);
            this.f3455a = k5;
            this.f3456b = k6;
            this.f3457c = mVar;
            this.f3458d = z4;
            this.f3459e = iVar;
        }

        public final void a(kotlin.j jVar) {
            t.f(jVar, "entry");
            this.f3455a.a = true;
            this.f3456b.a = true;
            this.f3457c.a0(jVar, this.f3458d, this.f3459e);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((kotlin.j) obj);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LO1/r;", "destination", "a", "(LO1/r;)LO1/r;"}, k = 3, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class j extends v implements Ka.l<r, r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f3460a = new j();

        j() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final r invoke(r rVar) {
            t.f(rVar, "destination");
            s parent = rVar.getParent();
            if (parent == null || parent.getStartDestId() != rVar.getId()) {
                return null;
            }
            return rVar.getParent();
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO1/r;", "destination", "", "a", "(LO1/r;)Ljava/lang/Boolean;"}, k = 3, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class k extends v implements Ka.l<r, Boolean> {
        k() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(r rVar) {
            t.f(rVar, "destination");
            return Boolean.valueOf(!m.this.backStackMap.containsKey(Integer.valueOf(rVar.getId())));
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LO1/r;", "destination", "a", "(LO1/r;)LO1/r;"}, k = 3, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class l extends v implements Ka.l<r, r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f3462a = new l();

        l() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final r invoke(r rVar) {
            t.f(rVar, "destination");
            s parent = rVar.getParent();
            if (parent == null || parent.getStartDestId() != rVar.getId()) {
                return null;
            }
            return rVar.getParent();
        }
    }

    /* JADX INFO: renamed from: O1.m$m, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NavController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO1/r;", "destination", "", "a", "(LO1/r;)Ljava/lang/Boolean;"}, k = 3, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class C0036m extends v implements Ka.l<r, Boolean> {
        C0036m() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(r rVar) {
            t.f(rVar, "destination");
            return Boolean.valueOf(!m.this.backStackMap.containsKey(Integer.valueOf(rVar.getId())));
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class n extends v implements Ka.l<String, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f3464a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(String str) {
            super(1);
            this.f3464a = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(String str) {
            return Boolean.valueOf(t.a(str, this.f3464a));
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO1/j;", "entry", "Lza/G;", "a", "(LO1/j;)V"}, k = 3, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class o extends v implements Ka.l<kotlin.j, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ K f3465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<kotlin.j> f3466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ M f3467c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ m f3468d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Bundle f3469e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(K k5, List<kotlin.j> list, M m5, m mVar, Bundle bundle) {
            super(1);
            this.f3465a = k5;
            this.f3466b = list;
            this.f3467c = m5;
            this.f3468d = mVar;
            this.f3469e = bundle;
        }

        public final void a(kotlin.j jVar) {
            List<kotlin.j> listK;
            t.f(jVar, "entry");
            this.f3465a.a = true;
            int iIndexOf = this.f3466b.indexOf(jVar);
            if (iIndexOf != -1) {
                int i5 = iIndexOf + 1;
                listK = this.f3466b.subList(this.f3467c.a, i5);
                this.f3467c.a = i5;
            } else {
                listK = q.k();
            }
            this.f3468d.n(jVar.getDestination(), this.f3469e, jVar, listK);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((kotlin.j) obj);
            return G.a;
        }
    }

    public m(Context context) {
        t.f(context, "context");
        this.context = context;
        for (Object obj : Ta.m.p(context, d.f3444a)) {
            if (((Context) obj) instanceof Activity) {
                this.activity = (Activity) obj;
                this.backQueue = new kotlin.collections.i<>();
                p<List<kotlin.j>> pVarA = z.a(q.k());
                this._visibleEntries = pVarA;
                this.visibleEntries = ab.f.b(pVarA);
                this.childToParentEntries = new LinkedHashMap();
                this.parentToChildCount = new LinkedHashMap();
                this.backStackMap = new LinkedHashMap();
                this.backStackStates = new LinkedHashMap();
                this.onDestinationChangedListeners = new CopyOnWriteArrayList<>();
                this.hostLifecycleState = AbstractC0862h.b.INITIALIZED;
                this.lifecycleObserver = new InterfaceC0865k() { // from class: O1.l
                    @Override // androidx.p005lifecycle.InterfaceC0865k
                    public final void h(InterfaceC0867m interfaceC0867m, AbstractC0862h.a aVar) {
                        m.J(this.f3404a, interfaceC0867m, aVar);
                    }
                };
                this.onBackPressedCallback = new h();
                this.enableOnBackPressedCallback = true;
                this._navigatorProvider = new D();
                this.navigatorState = new LinkedHashMap();
                this.entrySavedState = new LinkedHashMap();
                D d5 = this._navigatorProvider;
                d5.b(new t(d5));
                this._navigatorProvider.b(new C0583b(this.context));
                this.backStackEntriesToDispatch = new ArrayList();
                this.navInflater = za.l.a(new f());
                ab.o<kotlin.j> oVarB = ab.v.b(1, 0, Za.a.b, 2, (Object) null);
                this._currentBackStackEntryFlow = oVarB;
                this.currentBackStackEntryFlow = ab.f.a(oVarB);
            }
        }
        obj = null;
        this.activity = (Activity) obj;
        this.backQueue = new kotlin.collections.i<>();
        p<List<kotlin.j>> pVarA2 = z.a(q.k());
        this._visibleEntries = pVarA2;
        this.visibleEntries = ab.f.b(pVarA2);
        this.childToParentEntries = new LinkedHashMap();
        this.parentToChildCount = new LinkedHashMap();
        this.backStackMap = new LinkedHashMap();
        this.backStackStates = new LinkedHashMap();
        this.onDestinationChangedListeners = new CopyOnWriteArrayList<>();
        this.hostLifecycleState = AbstractC0862h.b.INITIALIZED;
        this.lifecycleObserver = new InterfaceC0865k() { // from class: O1.l
            @Override // androidx.p005lifecycle.InterfaceC0865k
            public final void h(InterfaceC0867m interfaceC0867m, AbstractC0862h.a aVar) {
                m.J(this.f3404a, interfaceC0867m, aVar);
            }
        };
        this.onBackPressedCallback = new h();
        this.enableOnBackPressedCallback = true;
        this._navigatorProvider = new D();
        this.navigatorState = new LinkedHashMap();
        this.entrySavedState = new LinkedHashMap();
        D d6 = this._navigatorProvider;
        d6.b(new t(d6));
        this._navigatorProvider.b(new C0583b(this.context));
        this.backStackEntriesToDispatch = new ArrayList();
        this.navInflater = za.l.a(new f());
        ab.o<kotlin.j> oVarB2 = ab.v.b(1, 0, Za.a.b, 2, (Object) null);
        this._currentBackStackEntryFlow = oVarB2;
        this.currentBackStackEntryFlow = ab.f.a(oVarB2);
    }

    private final int C() {
        kotlin.collections.i<kotlin.j> iVarX = x();
        int i5 = 0;
        if (iVarX != null && iVarX.isEmpty()) {
            return 0;
        }
        Iterator it = iVarX.iterator();
        while (it.hasNext()) {
            if (!(((kotlin.j) it.next()).getDestination() instanceof s) && (i5 = i5 + 1) < 0) {
                q.t();
            }
        }
        return i5;
    }

    private final List<kotlin.j> I(kotlin.collections.i<kotlin.k> backStackState) {
        r rVarD;
        ArrayList arrayList = new ArrayList();
        kotlin.j jVar = (kotlin.j) x().s();
        if (jVar == null || (rVarD = jVar.getDestination()) == null) {
            rVarD = D();
        }
        if (backStackState != null) {
            for (kotlin.k kVar : backStackState) {
                r rVarV = v(rVarD, kVar.getDestinationId());
                if (rVarV == null) {
                    throw new IllegalStateException(("Restore State failed: destination " + r.INSTANCE.b(this.context, kVar.getDestinationId()) + " cannot be found from the current destination " + rVarD).toString());
                }
                arrayList.add(kVar.c(this.context, rVarV, E(), this.viewModel));
                rVarD = rVarV;
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(m mVar, InterfaceC0867m interfaceC0867m, AbstractC0862h.a aVar) {
        t.f(mVar, "this$0");
        t.f(interfaceC0867m, "<anonymous parameter 0>");
        t.f(aVar, "event");
        AbstractC0862h.b bVarB = aVar.b();
        t.e(bVarB, "event.targetState");
        mVar.hostLifecycleState = bVarB;
        if (mVar._graph != null) {
            Iterator it = mVar.x().iterator();
            while (it.hasNext()) {
                ((kotlin.j) it.next()).i(aVar);
            }
        }
    }

    private final void K(kotlin.j child, kotlin.j parent) {
        this.childToParentEntries.put(child, parent);
        if (this.parentToChildCount.get(parent) == null) {
            this.parentToChildCount.put(parent, new AtomicInteger(0));
        }
        AtomicInteger atomicInteger = this.parentToChildCount.get(parent);
        t.c(atomicInteger);
        atomicInteger.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0102 A[LOOP:1: B:35:0x00fc->B:37:0x0102, LOOP_END] */
    private final void P(r node, Bundle args, w navOptions, C.a navigatorExtras) {
        boolean z4;
        r destination;
        Iterator<T> it;
        Iterator<T> it2 = this.navigatorState.values().iterator();
        while (true) {
            z4 = true;
            if (!it2.hasNext()) {
                break;
            } else {
                ((b) it2.next()).i(true);
            }
        }
        K k5 = new K();
        boolean zY = (navOptions == null || navOptions.getPopUpToId() == -1) ? false : Y(navOptions.getPopUpToId(), navOptions.getPopUpToInclusive(), navOptions.getPopUpToSaveState());
        Bundle bundleH = node.h(args);
        if (navOptions == null || !navOptions.getRestoreState() || !this.backStackMap.containsKey(Integer.valueOf(node.getId()))) {
            kotlin.j jVarA = A();
            C<? extends r> cD = this._navigatorProvider.d(node.getNavigatorName());
            if (navOptions == null || !navOptions.getSingleTop() || jVarA == null || (destination = jVarA.getDestination()) == null || node.getId() != destination.getId()) {
                Q(cD, q.e(kotlin.j.Companion.b(kotlin.j.INSTANCE, this.context, node, bundleH, E(), this.viewModel, null, null, 96, null)), navOptions, navigatorExtras, new g(k5, this, node, bundleH));
            } else {
                o0((kotlin.j) x().removeLast());
                kotlin.j jVar = new kotlin.j(jVarA, bundleH);
                x().addLast(jVar);
                s parent = jVar.getDestination().getParent();
                if (parent != null) {
                    K(jVar, y(parent.getId()));
                }
                cD.g(jVar);
            }
            q0();
            it = this.navigatorState.values().iterator();
            while (it.hasNext()) {
                ((b) it.next()).i(false);
            }
            if (!zY || k5.a || z4) {
                s();
            } else {
                p0();
                return;
            }
        }
        k5.a = e0(node.getId(), bundleH, navOptions, navigatorExtras);
        z4 = false;
        q0();
        it = this.navigatorState.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).i(false);
        }
        if (zY) {
        }
        s();
    }

    private final void Q(C<? extends r> c5, List<kotlin.j> list, w wVar, C.a aVar, Ka.l<? super kotlin.j, G> lVar) {
        this.addToBackStackHandler = lVar;
        c5.e(list, wVar, aVar);
        this.addToBackStackHandler = null;
    }

    private final void S(Bundle startDestinationArgs) {
        Activity activity;
        ArrayList<String> stringArrayList;
        Bundle bundle = this.navigatorStateToRestore;
        if (bundle != null && (stringArrayList = bundle.getStringArrayList("android-support-nav:controller:navigatorState:names")) != null) {
            for (String str : stringArrayList) {
                D d5 = this._navigatorProvider;
                t.e(str, "name");
                C cD = d5.d(str);
                Bundle bundle2 = bundle.getBundle(str);
                if (bundle2 != null) {
                    cD.h(bundle2);
                }
            }
        }
        Parcelable[] parcelableArr = this.backStackToRestore;
        if (parcelableArr != null) {
            for (Parcelable parcelable : parcelableArr) {
                kotlin.k kVar = (kotlin.k) parcelable;
                r rVarU = u(kVar.getDestinationId());
                if (rVarU == null) {
                    throw new IllegalStateException("Restoring the Navigation back stack failed: destination " + r.INSTANCE.b(this.context, kVar.getDestinationId()) + " cannot be found from the current destination " + B());
                }
                kotlin.j jVarC = kVar.c(this.context, rVarU, E(), this.viewModel);
                C<? extends r> cD2 = this._navigatorProvider.d(rVarU.getNavigatorName());
                Map<C<? extends r>, b> map = this.navigatorState;
                b bVar = map.get(cD2);
                if (bVar == null) {
                    bVar = new b(this, cD2);
                    map.put(cD2, bVar);
                }
                x().add(jVarC);
                bVar.k(jVarC);
                s parent = jVarC.getDestination().getParent();
                if (parent != null) {
                    K(jVarC, y(parent.getId()));
                }
            }
            q0();
            this.backStackToRestore = null;
        }
        Collection<C<? extends r>> collectionValues = this._navigatorProvider.e().values();
        ArrayList<C<? extends r>> arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!((C) obj).getIsAttached()) {
                arrayList.add(obj);
            }
        }
        for (C<? extends r> c5 : arrayList) {
            Map<C<? extends r>, b> map2 = this.navigatorState;
            b bVar2 = map2.get(c5);
            if (bVar2 == null) {
                bVar2 = new b(this, c5);
                map2.put(c5, bVar2);
            }
            c5.f(bVar2);
        }
        if (this._graph == null || !x().isEmpty()) {
            s();
            return;
        }
        if (!this.deepLinkHandled && (activity = this.activity) != null) {
            t.c(activity);
            if (H(activity.getIntent())) {
                return;
            }
        }
        s sVar = this._graph;
        t.c(sVar);
        P(sVar, startDestinationArgs, null, null);
    }

    private final void X(C<? extends r> c5, kotlin.j jVar, boolean z4, Ka.l<? super kotlin.j, G> lVar) {
        this.popFromBackStackHandler = lVar;
        c5.j(jVar, z4);
        this.popFromBackStackHandler = null;
    }

    private final boolean Y(int destinationId, boolean inclusive, boolean saveState) {
        r destination;
        m mVar;
        boolean z4;
        if (x().isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = q.M0(x()).iterator();
        do {
            if (!it.hasNext()) {
                destination = null;
                break;
            }
            destination = ((kotlin.j) it.next()).getDestination();
            C cD = this._navigatorProvider.d(destination.getNavigatorName());
            if (inclusive || destination.getId() != destinationId) {
                arrayList.add(cD);
            }
        } while (destination.getId() != destinationId);
        if (destination == null) {
            Log.i("NavController", "Ignoring popBackStack to destination " + r.INSTANCE.b(this.context, destinationId) + " as it was not found on the current back stack");
            return false;
        }
        K k5 = new K();
        kotlin.collections.i<kotlin.k> iVar = new kotlin.collections.i<>();
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                mVar = this;
                z4 = saveState;
                break;
            }
            C<? extends r> c5 = (C) it2.next();
            K k6 = new K();
            mVar = this;
            z4 = saveState;
            mVar.X(c5, (kotlin.j) this.x().last(), z4, new i(k6, k5, mVar, z4, iVar));
            if (!k6.a) {
                break;
            }
            this = mVar;
            saveState = z4;
        }
        if (z4) {
            if (!inclusive) {
                for (r rVar : Ta.m.O(Ta.m.p(destination, j.f3460a), mVar.new k())) {
                    Map<Integer, String> map = mVar.backStackMap;
                    Integer numValueOf = Integer.valueOf(rVar.getId());
                    kotlin.k kVar = (kotlin.k) iVar.n();
                    map.put(numValueOf, kVar != null ? kVar.getId() : null);
                }
            }
            if (!iVar.isEmpty()) {
                kotlin.k kVar2 = (kotlin.k) iVar.first();
                Iterator it3 = Ta.m.O(Ta.m.p(mVar.u(kVar2.getDestinationId()), l.f3462a), mVar.new C0036m()).iterator();
                while (it3.hasNext()) {
                    mVar.backStackMap.put(Integer.valueOf(((r) it3.next()).getId()), kVar2.getId());
                }
                mVar.backStackStates.put(kVar2.getId(), iVar);
            }
        }
        mVar.q0();
        return k5.a;
    }

    static /* synthetic */ boolean Z(m mVar, int i5, boolean z4, boolean z5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStackInternal");
        }
        if ((i6 & 4) != 0) {
            z5 = false;
        }
        return mVar.Y(i5, z4, z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0(kotlin.j popUpTo, boolean saveState, kotlin.collections.i<kotlin.k> savedState) {
        kotlin.n nVar;
        x<Set<kotlin.j>> xVarC;
        Set set;
        kotlin.j jVar = (kotlin.j) x().last();
        if (!t.a(jVar, popUpTo)) {
            throw new IllegalStateException(("Attempted to pop " + popUpTo.getDestination() + ", which is not the top of the back stack (" + jVar.getDestination() + ')').toString());
        }
        x().removeLast();
        b bVar = this.navigatorState.get(get_navigatorProvider().d(jVar.getDestination().getNavigatorName()));
        boolean z4 = true;
        if ((bVar == null || (xVarC = bVar.c()) == null || (set = (Set) xVarC.getValue()) == null || !set.contains(jVar)) && !this.parentToChildCount.containsKey(jVar)) {
            z4 = false;
        }
        AbstractC0862h.b state = jVar.getLifecycle().getState();
        AbstractC0862h.b bVar2 = AbstractC0862h.b.CREATED;
        if (state.b(bVar2)) {
            if (saveState) {
                jVar.l(bVar2);
                savedState.addFirst(new kotlin.k(jVar));
            }
            if (z4) {
                jVar.l(bVar2);
            } else {
                jVar.l(AbstractC0862h.b.DESTROYED);
                o0(jVar);
            }
        }
        if (saveState || z4 || (nVar = this.viewModel) == null) {
            return;
        }
        nVar.x(jVar.getId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void b0(m mVar, kotlin.j jVar, boolean z4, kotlin.collections.i iVar, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popEntryFromBackStack");
        }
        if ((i5 & 2) != 0) {
            z4 = false;
        }
        if ((i5 & 4) != 0) {
            iVar = new kotlin.collections.i();
        }
        mVar.a0(jVar, z4, iVar);
    }

    private final boolean e0(int id, Bundle args, w navOptions, C.a navigatorExtras) {
        kotlin.j jVar;
        r destination;
        if (!this.backStackMap.containsKey(Integer.valueOf(id))) {
            return false;
        }
        String str = this.backStackMap.get(Integer.valueOf(id));
        q.G(this.backStackMap.values(), new n(str));
        List<kotlin.j> listI = I((kotlin.collections.i) V.d(this.backStackStates).remove(str));
        ArrayList<List<kotlin.j>> arrayList = new ArrayList();
        ArrayList<kotlin.j> arrayList2 = new ArrayList();
        for (Object obj : listI) {
            if (!(((kotlin.j) obj).getDestination() instanceof s)) {
                arrayList2.add(obj);
            }
        }
        for (kotlin.j jVar2 : arrayList2) {
            List list = (List) q.z0(arrayList);
            if (t.a((list == null || (jVar = (kotlin.j) q.x0(list)) == null || (destination = jVar.getDestination()) == null) ? null : destination.getNavigatorName(), jVar2.getDestination().getNavigatorName())) {
                list.add(jVar2);
            } else {
                arrayList.add(q.q(new kotlin.j[]{jVar2}));
            }
        }
        K k5 = new K();
        for (List<kotlin.j> list2 : arrayList) {
            m mVar = this;
            Bundle bundle = args;
            mVar.Q(this._navigatorProvider.d(((kotlin.j) q.l0(list2)).getDestination().getNavigatorName()), list2, navOptions, navigatorExtras, new o(k5, listI, new M(), mVar, bundle));
            args = bundle;
            this = mVar;
        }
        return k5.a;
    }

    private final boolean m0() {
        int i5 = 0;
        if (!this.deepLinkHandled) {
            return false;
        }
        Activity activity = this.activity;
        t.c(activity);
        Intent intent = activity.getIntent();
        Bundle extras = intent.getExtras();
        t.c(extras);
        int[] intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
        t.c(intArray);
        List listS0 = kotlin.collections.j.s0(intArray);
        ArrayList parcelableArrayList = extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
        int iIntValue = ((Number) q.J(listS0)).intValue();
        if (parcelableArrayList != null) {
        }
        if (listS0.isEmpty()) {
            return false;
        }
        r rVarV = v(D(), iIntValue);
        if (rVarV instanceof s) {
            iIntValue = s.INSTANCE.a((s) rVarV).getId();
        }
        r rVarB = B();
        if (rVarB == null || iIntValue != rVarB.getId()) {
            return false;
        }
        p pVarR = r();
        Bundle bundleA = p047j0.d.a(w.a("android-support-nav:controller:deepLinkIntent", intent));
        Bundle bundle = extras.getBundle("android-support-nav:controller:deepLinkExtras");
        if (bundle != null) {
            bundleA.putAll(bundle);
        }
        pVarR.e(bundleA);
        for (Object obj : listS0) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                q.u();
            }
            pVarR.a(((Number) obj).intValue(), parcelableArrayList != null ? (Bundle) parcelableArrayList.get(i5) : null);
            i5 = i6;
        }
        pVarR.b().n();
        Activity activity2 = this.activity;
        if (activity2 == null) {
            return true;
        }
        activity2.finish();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(r node, Bundle finalArgs, kotlin.j backStackEntry, List<kotlin.j> restoredEntries) {
        m mVar;
        Bundle bundle;
        kotlin.collections.i<kotlin.j> iVar;
        r destination;
        List<kotlin.j> list;
        s sVar;
        kotlin.j jVarPrevious;
        kotlin.j jVarPrevious2;
        List<kotlin.j> list2 = restoredEntries;
        r destination2 = backStackEntry.getDestination();
        if (destination2 instanceof InterfaceC0585d) {
            mVar = this;
            break;
        }
        do {
            if (x().isEmpty() || !(((kotlin.j) x().last()).getDestination() instanceof InterfaceC0585d)) {
                mVar = this;
                break;
            }
            mVar = this;
        } while (Z(mVar, ((kotlin.j) x().last()).getDestination().getId(), true, false, 4, null));
        kotlin.collections.i iVar2 = new kotlin.collections.i();
        kotlin.j jVar = null;
        if (node instanceof s) {
            r rVar = destination2;
            while (true) {
                t.c(rVar);
                s parent = rVar.getParent();
                if (parent != null) {
                    ListIterator<kotlin.j> listIterator = list2.listIterator(list2.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            jVarPrevious2 = null;
                            break;
                        }
                        jVarPrevious2 = listIterator.previous();
                    } while (!t.a(jVarPrevious2.getDestination(), parent));
                    kotlin.j jVarB = jVarPrevious2;
                    if (jVarB == null) {
                        bundle = finalArgs;
                        destination = destination2;
                        jVarB = kotlin.j.Companion.b(kotlin.j.INSTANCE, mVar.context, parent, bundle, mVar.E(), mVar.viewModel, null, null, 96, null);
                    } else {
                        bundle = finalArgs;
                        destination = destination2;
                    }
                    iVar2.addFirst(jVarB);
                    if (mVar.x().isEmpty() || ((kotlin.j) mVar.x().last()).getDestination() != parent) {
                        list = restoredEntries;
                        iVar = iVar2;
                    } else {
                        list = restoredEntries;
                        iVar = iVar2;
                        b0(mVar, (kotlin.j) mVar.x().last(), false, null, 6, null);
                    }
                } else {
                    bundle = finalArgs;
                    iVar = iVar2;
                    destination = destination2;
                    list = list2;
                }
                if (parent == null || parent == node) {
                    break;
                }
                list2 = list;
                rVar = parent;
                iVar2 = iVar;
                destination2 = destination;
            }
        } else {
            bundle = finalArgs;
            iVar = iVar2;
            destination = destination2;
            list = list2;
            backStackEntry = backStackEntry;
        }
        r destination3 = iVar.isEmpty() ? destination : ((kotlin.j) iVar.first()).getDestination();
        while (destination3 != null && mVar.u(destination3.getId()) == null) {
            s parent2 = destination3.getParent();
            if (parent2 != null) {
                ListIterator<kotlin.j> listIterator2 = list.listIterator(list.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        jVarPrevious = null;
                        break;
                    }
                    jVarPrevious = listIterator2.previous();
                } while (!t.a(jVarPrevious.getDestination(), parent2));
                kotlin.j jVarB2 = jVarPrevious;
                if (jVarB2 == null) {
                    sVar = parent2;
                    jVarB2 = kotlin.j.Companion.b(kotlin.j.INSTANCE, mVar.context, sVar, parent2.h(bundle), mVar.E(), mVar.viewModel, null, null, 96, null);
                } else {
                    sVar = parent2;
                }
                iVar.addFirst(jVarB2);
            } else {
                sVar = parent2;
            }
            destination3 = sVar;
        }
        if (!iVar.isEmpty()) {
            destination = ((kotlin.j) iVar.last()).getDestination();
        }
        while (!mVar.x().isEmpty() && (((kotlin.j) mVar.x().last()).getDestination() instanceof s) && ((s) ((kotlin.j) mVar.x().last()).getDestination()).L(destination.getId(), false) == null) {
            b0(mVar, (kotlin.j) mVar.x().last(), false, null, 6, null);
        }
        kotlin.j jVar2 = (kotlin.j) mVar.x().n();
        if (jVar2 == null) {
            jVar2 = (kotlin.j) iVar.n();
        }
        if (!t.a(jVar2 != null ? jVar2.getDestination() : null, mVar._graph)) {
            ListIterator<kotlin.j> listIterator3 = list.listIterator(list.size());
            while (listIterator3.hasPrevious()) {
                kotlin.j jVarPrevious3 = listIterator3.previous();
                r destination4 = jVarPrevious3.getDestination();
                s sVar2 = mVar._graph;
                t.c(sVar2);
                if (t.a(destination4, sVar2)) {
                    jVar = jVarPrevious3;
                    break;
                }
            }
            kotlin.j jVarB3 = jVar;
            if (jVarB3 == null) {
                kotlin.j.Companion companion = kotlin.j.INSTANCE;
                Context context = mVar.context;
                s sVar3 = mVar._graph;
                t.c(sVar3);
                s sVar4 = mVar._graph;
                t.c(sVar4);
                jVarB3 = kotlin.j.Companion.b(companion, context, sVar3, sVar4.h(bundle), mVar.E(), mVar.viewModel, null, null, 96, null);
            }
            iVar.addFirst(jVarB3);
        }
        for (kotlin.j jVar3 : iVar) {
            b bVar = mVar.navigatorState.get(mVar._navigatorProvider.d(jVar3.getDestination().getNavigatorName()));
            if (bVar == null) {
                throw new IllegalStateException(("NavigatorBackStack for " + node.getNavigatorName() + " should already be created").toString());
            }
            bVar.k(jVar3);
        }
        mVar.x().addAll(iVar);
        mVar.x().add(backStackEntry);
        for (kotlin.j jVar4 : q.K0(iVar, backStackEntry)) {
            s parent3 = jVar4.getDestination().getParent();
            if (parent3 != null) {
                mVar.K(jVar4, mVar.y(parent3.getId()));
            }
        }
    }

    private final boolean n0() {
        r rVarB = B();
        t.c(rVarB);
        int id = rVarB.getId();
        for (s parent = rVarB.getParent(); parent != null; parent = parent.getParent()) {
            if (parent.getStartDestId() != id) {
                Bundle bundle = new Bundle();
                Activity activity = this.activity;
                if (activity != null) {
                    t.c(activity);
                    if (activity.getIntent() != null) {
                        Activity activity2 = this.activity;
                        t.c(activity2);
                        if (activity2.getIntent().getData() != null) {
                            Activity activity3 = this.activity;
                            t.c(activity3);
                            bundle.putParcelable("android-support-nav:controller:deepLinkIntent", activity3.getIntent());
                            s sVar = this._graph;
                            t.c(sVar);
                            Activity activity4 = this.activity;
                            t.c(activity4);
                            Intent intent = activity4.getIntent();
                            t.e(intent, "activity!!.intent");
                            r.b bVarX = sVar.x(new q(intent));
                            if (bVarX != null) {
                                bundle.putAll(bVarX.getDestination().h(bVarX.getMatchingArgs()));
                            }
                        }
                    }
                }
                p.g(new p(this), parent.getId(), null, 2, null).e(bundle).b().n();
                Activity activity5 = this.activity;
                if (activity5 == null) {
                    return true;
                }
                activity5.finish();
                return true;
            }
            id = parent.getId();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void o(m mVar, r rVar, Bundle bundle, kotlin.j jVar, List list, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addEntryToBackStack");
        }
        if ((i5 & 8) != 0) {
            list = q.k();
        }
        mVar.n(rVar, bundle, jVar, list);
    }

    private final boolean q(int destinationId) {
        Iterator<T> it = this.navigatorState.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).i(true);
        }
        boolean zE0 = e0(destinationId, null, null, null);
        Iterator<T> it2 = this.navigatorState.values().iterator();
        while (it2.hasNext()) {
            ((b) it2.next()).i(false);
        }
        return zE0 && Y(destinationId, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    private final void q0() {
        boolean z4;
        B b5 = this.onBackPressedCallback;
        if (this.enableOnBackPressedCallback) {
            z4 = C() > 1;
        }
        b5.setEnabled(z4);
    }

    private final boolean s() {
        while (!x().isEmpty() && (((kotlin.j) x().last()).getDestination() instanceof s)) {
            b0(this, (kotlin.j) x().last(), false, null, 6, null);
        }
        kotlin.j jVar = (kotlin.j) x().s();
        if (jVar != null) {
            this.backStackEntriesToDispatch.add(jVar);
        }
        this.dispatchReentrantCount++;
        p0();
        int i5 = this.dispatchReentrantCount - 1;
        this.dispatchReentrantCount = i5;
        if (i5 == 0) {
            List<kotlin.j> listE1 = q.e1(this.backStackEntriesToDispatch);
            this.backStackEntriesToDispatch.clear();
            for (kotlin.j jVar2 : listE1) {
                Iterator<c> it = this.onDestinationChangedListeners.iterator();
                while (it.hasNext()) {
                    it.next().a(this, jVar2.getDestination(), jVar2.getArguments());
                }
                this._currentBackStackEntryFlow.a(jVar2);
            }
            this._visibleEntries.a(c0());
        }
        return jVar != null;
    }

    private final r v(r rVar, int i5) {
        s parent;
        if (rVar.getId() == i5) {
            return rVar;
        }
        if (rVar instanceof s) {
            parent = (s) rVar;
        } else {
            parent = rVar.getParent();
            t.c(parent);
        }
        return parent.K(i5);
    }

    private final String w(int[] deepLink) {
        s sVar;
        s sVar2 = this._graph;
        int length = deepLink.length;
        int i5 = 0;
        while (true) {
            r rVarK = null;
            if (i5 >= length) {
                return null;
            }
            int i6 = deepLink[i5];
            if (i5 == 0) {
                s sVar3 = this._graph;
                t.c(sVar3);
                if (sVar3.getId() == i6) {
                    rVarK = this._graph;
                }
            } else {
                t.c(sVar2);
                rVarK = sVar2.K(i6);
            }
            if (rVarK == null) {
                return r.INSTANCE.b(this.context, i6);
            }
            if (i5 != deepLink.length - 1 && (rVarK instanceof s)) {
                while (true) {
                    sVar = (s) rVarK;
                    t.c(sVar);
                    if (!(sVar.K(sVar.getStartDestId()) instanceof s)) {
                        break;
                    }
                    rVarK = sVar.K(sVar.getStartDestId());
                }
                sVar2 = sVar;
            }
            i5++;
        }
    }

    public kotlin.j A() {
        return (kotlin.j) x().s();
    }

    public r B() {
        kotlin.j jVarA = A();
        if (jVarA != null) {
            return jVarA.getDestination();
        }
        return null;
    }

    public s D() {
        s sVar = this._graph;
        if (sVar == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()");
        }
        if (sVar != null) {
            return sVar;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavGraph");
    }

    public final AbstractC0862h.b E() {
        return this.lifecycleOwner == null ? AbstractC0862h.b.CREATED : this.hostLifecycleState;
    }

    public v F() {
        return (v) this.navInflater.getValue();
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public D get_navigatorProvider() {
        return this._navigatorProvider;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    public boolean H(Intent intent) {
        int[] iArr;
        r rVarK;
        s sVar;
        Bundle bundle;
        int i5 = 0;
        if (intent == null) {
            return false;
        }
        Bundle extras = intent.getExtras();
        int[] intArray = extras != null ? extras.getIntArray("android-support-nav:controller:deepLinkIds") : null;
        ArrayList parcelableArrayList = extras != null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        if (intArray == null || intArray.length == 0) {
            s sVar2 = this._graph;
            t.c(sVar2);
            r.b bVarX = sVar2.x(new q(intent));
            if (bVarX != null) {
                r destination = bVarX.getDestination();
                int[] iArrK = r.k(destination, null, 1, null);
                Bundle bundleH = destination.h(bVarX.getMatchingArgs());
                if (bundleH != null) {
                    bundle2.putAll(bundleH);
                }
                iArr = iArrK;
                parcelableArrayList = null;
            } else {
                iArr = intArray;
            }
        } else {
            iArr = intArray;
        }
        if (iArr == null || iArr.length == 0) {
            return false;
        }
        String strW = w(iArr);
        if (strW != null) {
            Log.i("NavController", "Could not find destination " + strW + " in the navigation graph, ignoring the deep link from " + intent);
            return false;
        }
        bundle2.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
        int length = iArr.length;
        Bundle[] bundleArr = new Bundle[length];
        for (int i6 = 0; i6 < length; i6++) {
            Bundle bundle4 = new Bundle();
            bundle4.putAll(bundle2);
            if (parcelableArrayList != null && (bundle = (Bundle) parcelableArrayList.get(i6)) != null) {
                bundle4.putAll(bundle);
            }
            bundleArr[i6] = bundle4;
        }
        int flags = intent.getFlags();
        int i7 = 268435456 & flags;
        if (i7 != 0 && (flags & 32768) == 0) {
            intent.addFlags(32768);
            androidx.core.app.v vVarD = androidx.core.app.v.i(this.context).d(intent);
            t.e(vVarD, "create(context)\n        …ntWithParentStack(intent)");
            vVarD.n();
            Activity activity = this.activity;
            if (activity != null) {
                activity.finish();
                activity.overridePendingTransition(0, 0);
            }
            return true;
        }
        if (i7 != 0) {
            if (!x().isEmpty()) {
                s sVar3 = this._graph;
                t.c(sVar3);
                Z(this, sVar3.getId(), true, false, 4, null);
            }
            while (i5 < iArr.length) {
                int i8 = iArr[i5];
                int i9 = i5 + 1;
                Bundle bundle5 = bundleArr[i5];
                r rVarU = u(i8);
                if (rVarU == null) {
                    throw new IllegalStateException("Deep Linking failed: destination " + r.INSTANCE.b(this.context, i8) + " cannot be found from the current destination " + B());
                }
                P(rVarU, bundle5, Function1.a(new e(rVarU, this)), null);
                i5 = i9;
            }
            return true;
        }
        s sVar4 = this._graph;
        int length2 = iArr.length;
        for (int i10 = 0; i10 < length2; i10++) {
            int i11 = iArr[i10];
            Bundle bundle6 = bundleArr[i10];
            if (i10 == 0) {
                rVarK = this._graph;
            } else {
                t.c(sVar4);
                rVarK = sVar4.K(i11);
            }
            if (rVarK == null) {
                throw new IllegalStateException("Deep Linking failed: destination " + r.INSTANCE.b(this.context, i11) + " cannot be found in graph " + sVar4);
            }
            if (i10 == iArr.length - 1) {
                w.a aVar = new w.a();
                s sVar5 = this._graph;
                t.c(sVar5);
                P(rVarK, bundle6, w.a.i(aVar, sVar5.getId(), true, false, 4, null).b(0).c(0).a(), null);
            } else if (rVarK instanceof s) {
                while (true) {
                    sVar = (s) rVarK;
                    t.c(sVar);
                    if (!(sVar.K(sVar.getStartDestId()) instanceof s)) {
                        break;
                    }
                    rVarK = sVar.K(sVar.getStartDestId());
                }
                sVar4 = sVar;
            }
        }
        this.deepLinkHandled = true;
        return true;
    }

    public void L(int resId) {
        M(resId, null);
    }

    public void M(int resId, Bundle args) {
        N(resId, args, null);
    }

    public void N(int resId, Bundle args, w navOptions) {
        O(resId, args, navOptions, null);
    }

    public void O(int resId, Bundle args, w navOptions, C.a navigatorExtras) {
        int destinationId;
        r destination = x().isEmpty() ? this._graph : ((kotlin.j) x().last()).getDestination();
        if (destination == null) {
            throw new IllegalStateException("no current navigation node");
        }
        C0586e c0586eN = destination.n(resId);
        Bundle bundle = null;
        if (c0586eN != null) {
            if (navOptions == null) {
                navOptions = c0586eN.getNavOptions();
            }
            destinationId = c0586eN.getDestinationId();
            Bundle defaultArguments = c0586eN.getDefaultArguments();
            if (defaultArguments != null) {
                bundle = new Bundle();
                bundle.putAll(defaultArguments);
            }
        } else {
            destinationId = resId;
        }
        if (args != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putAll(args);
        }
        if (destinationId == 0 && navOptions != null && navOptions.getPopUpToId() != -1) {
            U(navOptions.getPopUpToId(), navOptions.getPopUpToInclusive());
            return;
        }
        if (destinationId == 0) {
            throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
        }
        r rVarU = u(destinationId);
        if (rVarU != null) {
            P(rVarU, bundle, navOptions, navigatorExtras);
            return;
        }
        r.Companion companion = r.INSTANCE;
        String strB = companion.b(this.context, destinationId);
        if (c0586eN == null) {
            throw new IllegalArgumentException("Navigation action/destination " + strB + " cannot be found from the current destination " + destination);
        }
        throw new IllegalArgumentException(("Navigation destination " + strB + " referenced from action " + companion.b(this.context, resId) + " cannot be found from the current destination " + destination).toString());
    }

    public boolean R() {
        Intent intent;
        if (C() != 1) {
            return T();
        }
        Activity activity = this.activity;
        Bundle extras = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getExtras();
        return (extras != null ? extras.getIntArray("android-support-nav:controller:deepLinkIds") : null) != null ? m0() : n0();
    }

    public boolean T() {
        if (x().isEmpty()) {
            return false;
        }
        r rVarB = B();
        t.c(rVarB);
        return U(rVarB.getId(), true);
    }

    public boolean U(int destinationId, boolean inclusive) {
        return V(destinationId, inclusive, false);
    }

    public boolean V(int destinationId, boolean inclusive, boolean saveState) {
        return Y(destinationId, inclusive, saveState) && s();
    }

    public final void W(kotlin.j popUpTo, a<G> onComplete) {
        t.f(popUpTo, "popUpTo");
        t.f(onComplete, "onComplete");
        int iIndexOf = x().indexOf(popUpTo);
        if (iIndexOf < 0) {
            Log.i("NavController", "Ignoring pop of " + popUpTo + " as it was not found on the current back stack");
            return;
        }
        int i5 = iIndexOf + 1;
        if (i5 != x().size()) {
            Y(((kotlin.j) x().get(i5)).getDestination().getId(), true, false);
        }
        b0(this, popUpTo, false, null, 6, null);
        onComplete.invoke();
        q0();
        s();
    }

    public final List<kotlin.j> c0() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.navigatorState.values().iterator();
        while (it.hasNext()) {
            Iterable iterable = (Iterable) ((b) it.next()).c().getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                kotlin.j jVar = (kotlin.j) obj;
                if (!arrayList.contains(jVar) && !jVar.getMaxLifecycle().b(AbstractC0862h.b.STARTED)) {
                    arrayList2.add(obj);
                }
            }
            q.B(arrayList, arrayList2);
        }
        kotlin.collections.i<kotlin.j> iVarX = x();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : iVarX) {
            kotlin.j jVar2 = (kotlin.j) obj2;
            if (!arrayList.contains(jVar2) && jVar2.getMaxLifecycle().b(AbstractC0862h.b.STARTED)) {
                arrayList3.add(obj2);
            }
        }
        q.B(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!(((kotlin.j) obj3).getDestination() instanceof s)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public void d0(Bundle navState) {
        if (navState == null) {
            return;
        }
        navState.setClassLoader(this.context.getClassLoader());
        this.navigatorStateToRestore = navState.getBundle("android-support-nav:controller:navigatorState");
        this.backStackToRestore = navState.getParcelableArray("android-support-nav:controller:backStack");
        this.backStackStates.clear();
        int[] intArray = navState.getIntArray("android-support-nav:controller:backStackDestIds");
        ArrayList<String> stringArrayList = navState.getStringArrayList("android-support-nav:controller:backStackIds");
        if (intArray != null && stringArrayList != null) {
            int length = intArray.length;
            int i5 = 0;
            int i6 = 0;
            while (i5 < length) {
                this.backStackMap.put(Integer.valueOf(intArray[i5]), stringArrayList.get(i6));
                i5++;
                i6++;
            }
        }
        ArrayList<String> stringArrayList2 = navState.getStringArrayList("android-support-nav:controller:backStackStates");
        if (stringArrayList2 != null) {
            for (String str : stringArrayList2) {
                Parcelable[] parcelableArray = navState.getParcelableArray("android-support-nav:controller:backStackStates:" + str);
                if (parcelableArray != null) {
                    Map<String, kotlin.collections.i<kotlin.k>> map = this.backStackStates;
                    t.e(str, "id");
                    kotlin.collections.i<kotlin.k> iVar = new kotlin.collections.i<>(parcelableArray.length);
                    Iterator itA = kotlin.jvm.internal.c.a(parcelableArray);
                    while (itA.hasNext()) {
                        Parcelable parcelable = (Parcelable) itA.next();
                        if (parcelable == null) {
                            throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                        }
                        iVar.add((kotlin.k) parcelable);
                    }
                    map.put(str, iVar);
                }
            }
        }
        this.deepLinkHandled = navState.getBoolean("android-support-nav:controller:deepLinkHandled");
    }

    public Bundle f0() {
        Bundle bundle;
        ArrayList<String> arrayList = new ArrayList<>();
        Bundle bundle2 = new Bundle();
        for (Map.Entry<String, C<? extends r>> entry : this._navigatorProvider.e().entrySet()) {
            String key = entry.getKey();
            Bundle bundleI = entry.getValue().i();
            if (bundleI != null) {
                arrayList.add(key);
                bundle2.putBundle(key, bundleI);
            }
        }
        if (arrayList.isEmpty()) {
            bundle = null;
        } else {
            bundle = new Bundle();
            bundle2.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
            bundle.putBundle("android-support-nav:controller:navigatorState", bundle2);
        }
        if (!x().isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Parcelable[] parcelableArr = new Parcelable[x().size()];
            Iterator it = x().iterator();
            int i5 = 0;
            while (it.hasNext()) {
                parcelableArr[i5] = new kotlin.k((kotlin.j) it.next());
                i5++;
            }
            bundle.putParcelableArray("android-support-nav:controller:backStack", parcelableArr);
        }
        if (!this.backStackMap.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            int[] iArr = new int[this.backStackMap.size()];
            ArrayList<String> arrayList2 = new ArrayList<>();
            int i6 = 0;
            for (Map.Entry<Integer, String> entry2 : this.backStackMap.entrySet()) {
                int iIntValue = entry2.getKey().intValue();
                String value = entry2.getValue();
                iArr[i6] = iIntValue;
                arrayList2.add(value);
                i6++;
            }
            bundle.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
            bundle.putStringArrayList("android-support-nav:controller:backStackIds", arrayList2);
        }
        if (!this.backStackStates.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            ArrayList<String> arrayList3 = new ArrayList<>();
            for (Map.Entry<String, kotlin.collections.i<kotlin.k>> entry3 : this.backStackStates.entrySet()) {
                String key2 = entry3.getKey();
                kotlin.collections.i<kotlin.k> value2 = entry3.getValue();
                arrayList3.add(key2);
                Parcelable[] parcelableArr2 = new Parcelable[value2.size()];
                int i7 = 0;
                for (Object obj : value2) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        q.u();
                    }
                    parcelableArr2[i7] = (kotlin.k) obj;
                    i7 = i8;
                }
                bundle.putParcelableArray("android-support-nav:controller:backStackStates:" + key2, parcelableArr2);
            }
            bundle.putStringArrayList("android-support-nav:controller:backStackStates", arrayList3);
        }
        if (this.deepLinkHandled) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android-support-nav:controller:deepLinkHandled", this.deepLinkHandled);
        }
        return bundle;
    }

    public void g0(int graphResId) {
        i0(F().b(graphResId), null);
    }

    public void h0(int graphResId, Bundle startDestinationArgs) {
        i0(F().b(graphResId), startDestinationArgs);
    }

    public void i0(s graph, Bundle startDestinationArgs) {
        m mVar;
        t.f(graph, "graph");
        if (!t.a(this._graph, graph)) {
            s sVar = this._graph;
            if (sVar != null) {
                for (Integer num : new ArrayList(this.backStackMap.keySet())) {
                    t.e(num, "id");
                    q(num.intValue());
                }
                mVar = this;
                Z(mVar, sVar.getId(), true, false, 4, null);
            } else {
                mVar = this;
            }
            mVar._graph = graph;
            mVar.S(startDestinationArgs);
            return;
        }
        int iR = graph.P().r();
        for (int i5 = 0; i5 < iR; i5++) {
            r rVarS = graph.P().s(i5);
            s sVar2 = this._graph;
            t.c(sVar2);
            sVar2.P().q(i5, rVarS);
            kotlin.collections.i<kotlin.j> iVarX = x();
            ArrayList<kotlin.j> arrayList = new ArrayList();
            for (Object obj : iVarX) {
                kotlin.j jVar = (kotlin.j) obj;
                if (rVarS != null && jVar.getDestination().getId() == rVarS.getId()) {
                    arrayList.add(obj);
                }
            }
            for (kotlin.j jVar2 : arrayList) {
                t.e(rVarS, "newDestination");
                jVar2.k(rVarS);
            }
        }
    }

    public void j0(InterfaceC0867m owner) {
        AbstractC0862h lifecycle;
        t.f(owner, "owner");
        if (t.a(owner, this.lifecycleOwner)) {
            return;
        }
        InterfaceC0867m interfaceC0867m = this.lifecycleOwner;
        if (interfaceC0867m != null && (lifecycle = interfaceC0867m.getLifecycle()) != null) {
            lifecycle.c(this.lifecycleObserver);
        }
        this.lifecycleOwner = owner;
        owner.getLifecycle().a(this.lifecycleObserver);
    }

    public void k0(OnBackPressedDispatcher dispatcher) {
        t.f(dispatcher, "dispatcher");
        if (t.a(dispatcher, this.onBackPressedDispatcher)) {
            return;
        }
        InterfaceC0867m interfaceC0867m = this.lifecycleOwner;
        if (interfaceC0867m == null) {
            throw new IllegalStateException("You must call setLifecycleOwner() before calling setOnBackPressedDispatcher()");
        }
        this.onBackPressedCallback.remove();
        this.onBackPressedDispatcher = dispatcher;
        dispatcher.i(interfaceC0867m, this.onBackPressedCallback);
        AbstractC0862h lifecycle = interfaceC0867m.getLifecycle();
        lifecycle.c(this.lifecycleObserver);
        lifecycle.a(this.lifecycleObserver);
    }

    public void l0(androidx.p005lifecycle.M viewModelStore) {
        t.f(viewModelStore, "viewModelStore");
        kotlin.n nVar = this.viewModel;
        kotlin.n.Companion companion = kotlin.n.INSTANCE;
        if (t.a(nVar, companion.a(viewModelStore))) {
            return;
        }
        if (!x().isEmpty()) {
            throw new IllegalStateException("ViewModelStore should be set before setGraph call");
        }
        this.viewModel = companion.a(viewModelStore);
    }

    public final kotlin.j o0(kotlin.j child) {
        t.f(child, "child");
        kotlin.j jVarRemove = this.childToParentEntries.remove(child);
        if (jVarRemove == null) {
            return null;
        }
        AtomicInteger atomicInteger = this.parentToChildCount.get(jVarRemove);
        Integer numValueOf = atomicInteger != null ? Integer.valueOf(atomicInteger.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            b bVar = this.navigatorState.get(this._navigatorProvider.d(jVarRemove.getDestination().getNavigatorName()));
            if (bVar != null) {
                bVar.e(jVarRemove);
            }
            this.parentToChildCount.remove(jVarRemove);
        }
        return jVarRemove;
    }

    public void p(c listener) {
        t.f(listener, "listener");
        this.onDestinationChangedListeners.add(listener);
        if (x().isEmpty()) {
            return;
        }
        kotlin.j jVar = (kotlin.j) x().last();
        listener.a(this, jVar.getDestination(), jVar.getArguments());
    }

    public final void p0() {
        r parent;
        AtomicInteger atomicInteger;
        x<Set<kotlin.j>> xVarC;
        Set set;
        List<kotlin.j> listE1 = q.e1(x());
        if (listE1.isEmpty()) {
            return;
        }
        r destination = ((kotlin.j) q.x0(listE1)).getDestination();
        if (!(destination instanceof InterfaceC0585d)) {
            parent = null;
            break;
        }
        Iterator it = q.M0(listE1).iterator();
        while (true) {
            if (!it.hasNext()) {
                parent = null;
                break;
            }
            parent = ((kotlin.j) it.next()).getDestination();
            if (!(parent instanceof s) && !(parent instanceof InterfaceC0585d)) {
                break;
            }
        }
        HashMap map = new HashMap();
        for (kotlin.j jVar : q.M0(listE1)) {
            AbstractC0862h.b maxLifecycle = jVar.getMaxLifecycle();
            r destination2 = jVar.getDestination();
            if (destination != null && destination2.getId() == destination.getId()) {
                AbstractC0862h.b bVar = AbstractC0862h.b.RESUMED;
                if (maxLifecycle != bVar) {
                    b bVar2 = this.navigatorState.get(get_navigatorProvider().d(jVar.getDestination().getNavigatorName()));
                    if (t.a((bVar2 == null || (xVarC = bVar2.c()) == null || (set = (Set) xVarC.getValue()) == null) ? null : Boolean.valueOf(set.contains(jVar)), Boolean.TRUE) || ((atomicInteger = this.parentToChildCount.get(jVar)) != null && atomicInteger.get() == 0)) {
                        map.put(jVar, AbstractC0862h.b.STARTED);
                    } else {
                        map.put(jVar, bVar);
                    }
                }
                destination = destination.getParent();
            } else if (parent == null || destination2.getId() != parent.getId()) {
                jVar.l(AbstractC0862h.b.CREATED);
            } else {
                if (maxLifecycle == AbstractC0862h.b.RESUMED) {
                    jVar.l(AbstractC0862h.b.STARTED);
                } else {
                    AbstractC0862h.b bVar3 = AbstractC0862h.b.STARTED;
                    if (maxLifecycle != bVar3) {
                        map.put(jVar, bVar3);
                    }
                }
                parent = parent.getParent();
            }
        }
        for (kotlin.j jVar2 : listE1) {
            AbstractC0862h.b bVar4 = (AbstractC0862h.b) map.get(jVar2);
            if (bVar4 != null) {
                jVar2.l(bVar4);
            } else {
                jVar2.m();
            }
        }
    }

    public p r() {
        return new p(this);
    }

    public void t(boolean enabled) {
        this.enableOnBackPressedCallback = enabled;
        q0();
    }

    public final r u(int destinationId) {
        r destination;
        s sVar = this._graph;
        if (sVar == null) {
            return null;
        }
        t.c(sVar);
        if (sVar.getId() == destinationId) {
            return this._graph;
        }
        kotlin.j jVar = (kotlin.j) x().s();
        if (jVar == null || (destination = jVar.getDestination()) == null) {
            destination = this._graph;
            t.c(destination);
        }
        return v(destination, destinationId);
    }

    public kotlin.collections.i<kotlin.j> x() {
        return this.backQueue;
    }

    public kotlin.j y(int destinationId) {
        Object objPrevious;
        kotlin.collections.i<kotlin.j> iVarX = x();
        ListIterator listIterator = iVarX.listIterator(iVarX.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((kotlin.j) objPrevious).getDestination().getId() != destinationId);
        kotlin.j jVar = (kotlin.j) objPrevious;
        if (jVar != null) {
            return jVar;
        }
        throw new IllegalArgumentException(("No destination with ID " + destinationId + " is on the NavController's back stack. The current destination is " + B()).toString());
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final Context getContext() {
        return this.context;
    }
}
