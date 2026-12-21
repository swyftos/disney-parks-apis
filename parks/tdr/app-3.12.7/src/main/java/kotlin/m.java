package kotlin;

import Ka.a;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.InterfaceC2338k;
import androidx.p013lifecycle.InterfaceC2339l;
import androidx.p013lifecycle.InterfaceC2340m;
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
import p012ab.p;
import p012ab.v;
import p012ab.x;
import p012ab.z;
import p144kotlin.collections.C4415i;
import p144kotlin.collections.C4416j;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4432c;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.K;
import p144kotlin.jvm.internal.M;
import p144kotlin.jvm.internal.V;
import p337za.G;
import p337za.w;

/* JADX INFO: compiled from: NavController.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@p144kotlin.Metadata(d1 = {"\u0000À\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0016\u0018\u0000 ø\u00012\u00020\u0001:\u0006\u0089\u0001\u008e\u0001\u0092\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJS\u0010\u0016\u001a\u00020\t*\n\u0012\u0006\b\u0001\u0012\u00020\r0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JA\u0010\u001b\u001a\u00020\t*\n\u0012\u0006\b\u0001\u0012\u00020\r0\f2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010 \u001a\u00020\u00192\b\b\u0001\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b \u0010!J1\u0010%\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u00192\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\u00192\b\b\u0001\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0019H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0019H\u0002¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\u0019H\u0002¢\u0006\u0004\b,\u0010*J\u0019\u0010/\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010-H\u0003¢\u0006\u0004\b/\u00100J\u0019\u00104\u001a\u0004\u0018\u0001032\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u0004\u0018\u00010\r*\u00020\r2\b\b\u0001\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b6\u00107J5\u0010:\u001a\u00020\t2\u0006\u00108\u001a\u00020\r2\b\u00109\u001a\u0004\u0018\u00010-2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b:\u0010;J5\u0010=\u001a\u00020\u00192\u0006\u0010<\u001a\u00020\u001d2\b\u00109\u001a\u0004\u0018\u00010-2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b=\u0010>J%\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"H\u0002¢\u0006\u0004\b@\u0010AJ9\u0010E\u001a\u00020\t2\u0006\u00108\u001a\u00020\r2\b\u0010B\u001a\u0004\u0018\u00010-2\u0006\u0010C\u001a\u00020\u00062\u000e\b\u0002\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\tH\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010I\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020\t2\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0019H\u0017¢\u0006\u0004\bO\u0010*J!\u0010P\u001a\u00020\u00192\b\b\u0001\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0019H\u0017¢\u0006\u0004\bP\u0010QJ)\u0010R\u001a\u00020\u00192\b\b\u0001\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\bR\u0010!J%\u0010U\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00062\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\t0SH\u0000¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0019H\u0017¢\u0006\u0004\bW\u0010*J\u000f\u0010X\u001a\u00020\tH\u0000¢\u0006\u0004\bX\u0010HJ\u0015\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0000¢\u0006\u0004\bY\u0010ZJ\u0019\u0010\\\u001a\u00020\t2\b\b\u0001\u0010[\u001a\u00020\u001dH\u0017¢\u0006\u0004\b\\\u0010]J#\u0010^\u001a\u00020\t2\b\b\u0001\u0010[\u001a\u00020\u001d2\b\u0010.\u001a\u0004\u0018\u00010-H\u0017¢\u0006\u0004\b^\u0010_J!\u0010b\u001a\u00020\t2\u0006\u0010a\u001a\u00020`2\b\u0010.\u001a\u0004\u0018\u00010-H\u0017¢\u0006\u0004\bb\u0010cJ\u0019\u0010f\u001a\u00020\u00192\b\u0010e\u001a\u0004\u0018\u00010dH\u0017¢\u0006\u0004\bf\u0010gJ\u001b\u0010h\u001a\u0004\u0018\u00010\r2\b\b\u0001\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\bh\u0010iJ\u0019\u0010k\u001a\u00020\t2\b\b\u0001\u0010j\u001a\u00020\u001dH\u0017¢\u0006\u0004\bk\u0010]J#\u0010l\u001a\u00020\t2\b\b\u0001\u0010j\u001a\u00020\u001d2\b\u00109\u001a\u0004\u0018\u00010-H\u0017¢\u0006\u0004\bl\u0010_J-\u0010m\u001a\u00020\t2\b\b\u0001\u0010j\u001a\u00020\u001d2\b\u00109\u001a\u0004\u0018\u00010-2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\bm\u0010nJ7\u0010o\u001a\u00020\t2\b\b\u0001\u0010j\u001a\u00020\u001d2\b\u00109\u001a\u0004\u0018\u00010-2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0017¢\u0006\u0004\bo\u0010pJ\u000f\u0010r\u001a\u00020qH\u0016¢\u0006\u0004\br\u0010sJ\u0011\u0010t\u001a\u0004\u0018\u00010-H\u0017¢\u0006\u0004\bt\u0010uJ\u0019\u0010w\u001a\u00020\t2\b\u0010v\u001a\u0004\u0018\u00010-H\u0017¢\u0006\u0004\bw\u00100J\u0017\u0010z\u001a\u00020\t2\u0006\u0010y\u001a\u00020xH\u0017¢\u0006\u0004\bz\u0010{J\u0017\u0010~\u001a\u00020\t2\u0006\u0010}\u001a\u00020|H\u0017¢\u0006\u0004\b~\u0010\u007fJ\u001b\u0010\u0081\u0001\u001a\u00020\t2\u0007\u0010\u0080\u0001\u001a\u00020\u0019H\u0017¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001c\u0010\u0085\u0001\u001a\u00020\t2\b\u0010\u0084\u0001\u001a\u00030\u0083\u0001H\u0017¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001c\u0010\u0087\u0001\u001a\u00020\u00062\b\b\u0001\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001b\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001c\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001b\u0010\u0097\u0001\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001b\u0010\u009a\u0001\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R#\u0010\u009f\u0001\u001a\f\u0012\u0005\u0012\u00030\u009c\u0001\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0019\u0010¢\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R%\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\"8WX\u0096\u0004¢\u0006\u0010\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001R$\u0010«\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000e0¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R)\u0010±\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000e0¬\u00018\u0006¢\u0006\u0010\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001R$\u0010µ\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R%\u0010¸\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030¶\u00010²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010´\u0001R&\u0010º\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u0001030²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010´\u0001R)\u0010»\u0001\u001a\u0015\u0012\u0004\u0012\u000203\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0²\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bE\u0010´\u0001R\u001b\u0010¾\u0001\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001a\u0010À\u0001\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bM\u0010¿\u0001R\u001b\u0010Ã\u0001\u001a\u0005\u0018\u00010Á\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b'\u0010Â\u0001R\u001d\u0010Æ\u0001\u001a\t\u0012\u0004\u0012\u00020K0Ä\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\br\u0010Å\u0001R)\u0010Í\u0001\u001a\u00030Ç\u00018@@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b,\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001R\u0018\u0010Ð\u0001\u001a\u00030Î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010Ï\u0001R\u0017\u0010Ó\u0001\u001a\u00030Ñ\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bh\u0010Ò\u0001R\u0018\u0010Ô\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b6\u0010¡\u0001R\u0019\u0010×\u0001\u001a\u00030Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b4\u0010Ö\u0001R1\u0010Ù\u0001\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\u0012\t\u0012\u00070Ø\u0001R\u00020\u00000²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010´\u0001R'\u0010Û\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010Ú\u0001R'\u0010Ü\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010Ú\u0001R$\u0010Þ\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00190²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010´\u0001R\u0018\u0010à\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bß\u0001\u0010@R\u001e\u0010ä\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060á\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R!\u0010é\u0001\u001a\u00030\u0091\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bå\u0001\u0010æ\u0001\u001a\u0006\bç\u0001\u0010è\u0001R\u001e\u0010ì\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060ê\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010ë\u0001R#\u0010ñ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060í\u00018\u0006¢\u0006\u0010\n\u0006\bç\u0001\u0010î\u0001\u001a\u0006\bï\u0001\u0010ð\u0001R\u0017\u0010ó\u0001\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\b\u001a\u0006\bâ\u0001\u0010ò\u0001R(\u0010a\u001a\u00020`2\u0006\u0010a\u001a\u00020`8W@WX\u0096\u000e¢\u0006\u0010\u001a\u0006\bå\u0001\u0010ô\u0001\"\u0006\bõ\u0001\u0010ö\u0001R,\u0010÷\u0001\u001a\u00030Õ\u00012\b\u0010÷\u0001\u001a\u00030Õ\u00018V@WX\u0096\u000e¢\u0006\u0010\u001a\u0006\bø\u0001\u0010ù\u0001\"\u0006\bú\u0001\u0010û\u0001R\u0019\u0010ý\u0001\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\b\u001a\u0006\bß\u0001\u0010ü\u0001R\u0019\u0010ÿ\u0001\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\b\u001a\u0006\bÝ\u0001\u0010þ\u0001¨\u0006\u0080\u0002"}, d2 = {"LN1/m;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "LN1/j;", "child", "parent", "Lza/G;", "K", "(LN1/j;LN1/j;)V", "LN1/C;", "LN1/r;", "", "entries", "LN1/w;", "navOptions", "LN1/C$a;", "navigatorExtras", "Lkotlin/Function1;", "handler", "Q", "(LN1/C;Ljava/util/List;LN1/w;LN1/C$a;LKa/l;)V", "popUpTo", "", "saveState", "X", "(LN1/C;LN1/j;ZLKa/l;)V", "", "destinationId", "inclusive", "Y", "(IZZ)Z", "Lkotlin/collections/i;", "LN1/k;", "savedState", "a0", "(LN1/j;ZLkotlin/collections/i;)V", "q", "(I)Z", "m0", "()Z", "n0", "s", "Landroid/os/Bundle;", "startDestinationArgs", "S", "(Landroid/os/Bundle;)V", "", "deepLink", "", "w", "([I)Ljava/lang/String;", "v", "(LN1/r;I)LN1/r;", "node", "args", "P", "(LN1/r;Landroid/os/Bundle;LN1/w;LN1/C$a;)V", "id", "e0", "(ILandroid/os/Bundle;LN1/w;LN1/C$a;)Z", "backStackState", "I", "(Lkotlin/collections/i;)Ljava/util/List;", "finalArgs", "backStackEntry", "restoredEntries", "n", "(LN1/r;Landroid/os/Bundle;LN1/j;Ljava/util/List;)V", "q0", "()V", "o0", "(LN1/j;)LN1/j;", "LN1/m$c;", "listener", "p", "(LN1/m$c;)V", "T", "U", "(IZ)Z", "V", "Lkotlin/Function0;", "onComplete", "W", "(LN1/j;LKa/a;)V", "R", "p0", "c0", "()Ljava/util/List;", "graphResId", "g0", "(I)V", "h0", "(ILandroid/os/Bundle;)V", "LN1/s;", "graph", "i0", "(LN1/s;Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "H", "(Landroid/content/Intent;)Z", "u", "(I)LN1/r;", "resId", "L", "M", "N", "(ILandroid/os/Bundle;LN1/w;)V", "O", "(ILandroid/os/Bundle;LN1/w;LN1/C$a;)V", "LN1/p;", "r", "()LN1/p;", "f0", "()Landroid/os/Bundle;", "navState", "d0", "Landroidx/lifecycle/m;", "owner", "j0", "(Landroidx/lifecycle/m;)V", "Landroidx/activity/OnBackPressedDispatcher;", "dispatcher", "k0", "(Landroidx/activity/OnBackPressedDispatcher;)V", "enabled", "t", "(Z)V", "Landroidx/lifecycle/M;", "viewModelStore", "l0", "(Landroidx/lifecycle/M;)V", "y", "(I)LN1/j;", "a", "Landroid/content/Context;", "z", "()Landroid/content/Context;", "Landroid/app/Activity;", "b", "Landroid/app/Activity;", "activity", "LN1/v;", "c", "LN1/v;", "inflater", "d", "LN1/s;", "_graph", "e", "Landroid/os/Bundle;", "navigatorStateToRestore", "", "Landroid/os/Parcelable;", "f", "[Landroid/os/Parcelable;", "backStackToRestore", "g", "Z", "deepLinkHandled", "h", "Lkotlin/collections/i;", "x", "()Lkotlin/collections/i;", "backQueue", "Lab/p;", "i", "Lab/p;", "_visibleEntries", "Lab/x;", "j", "Lab/x;", "getVisibleEntries", "()Lab/x;", "visibleEntries", "", "k", "Ljava/util/Map;", "childToParentEntries", "Ljava/util/concurrent/atomic/AtomicInteger;", "l", "parentToChildCount", "m", "backStackMap", "backStackStates", "o", "Landroidx/lifecycle/m;", "lifecycleOwner", "Landroidx/activity/OnBackPressedDispatcher;", "onBackPressedDispatcher", "LN1/n;", "LN1/n;", "viewModel", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onDestinationChangedListeners", "Landroidx/lifecycle/h$b;", "Landroidx/lifecycle/h$b;", "E", "()Landroidx/lifecycle/h$b;", "setHostLifecycleState$navigation_runtime_release", "(Landroidx/lifecycle/h$b;)V", "hostLifecycleState", "Landroidx/lifecycle/l;", "Landroidx/lifecycle/l;", "lifecycleObserver", "Landroidx/activity/B;", "Landroidx/activity/B;", "onBackPressedCallback", "enableOnBackPressedCallback", "LN1/D;", "LN1/D;", "_navigatorProvider", "LN1/m$b;", "navigatorState", "LKa/l;", "addToBackStackHandler", "popFromBackStackHandler", "A", "entrySavedState", "B", "dispatchReentrantCount", "", "C", "Ljava/util/List;", "backStackEntriesToDispatch", "D", "Lza/k;", "F", "()LN1/v;", "navInflater", "Lab/o;", "Lab/o;", "_currentBackStackEntryFlow", "Lab/d;", "Lab/d;", "getCurrentBackStackEntryFlow", "()Lab/d;", "currentBackStackEntryFlow", "()I", "destinationCountOnBackStack", "()LN1/s;", "setGraph", "(LN1/s;)V", "navigatorProvider", "G", "()LN1/D;", "setNavigatorProvider", "(LN1/D;)V", "()LN1/r;", "currentDestination", "()LN1/j;", "currentBackStackEntry", "navigation-runtime_release"}, k = 1, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public class m {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static boolean f9044H = true;

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final Map<kotlin.j, Boolean> entrySavedState;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private int dispatchReentrantCount;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final List<kotlin.j> backStackEntriesToDispatch;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final p337za.k navInflater;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final p012ab.o<kotlin.j> _currentBackStackEntryFlow;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final p012ab.d<kotlin.j> currentBackStackEntryFlow;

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
    private final C4415i<kotlin.j> backQueue;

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
    private final Map<String, C4415i<kotlin.k>> backStackStates;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2340m lifecycleOwner;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private OnBackPressedDispatcher onBackPressedDispatcher;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private kotlin.n viewModel;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final CopyOnWriteArrayList<c> onDestinationChangedListeners;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private AbstractC2335h.b hostLifecycleState;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2339l lifecycleObserver;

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
    @p144kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ!\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u000bR\u001f\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"LN1/m$b;", "LN1/E;", "LN1/C;", "LN1/r;", "navigator", "<init>", "(LN1/m;LN1/C;)V", "LN1/j;", "backStackEntry", "Lza/G;", "h", "(LN1/j;)V", "k", "destination", "Landroid/os/Bundle;", "arguments", "a", "(LN1/r;Landroid/os/Bundle;)LN1/j;", "popUpTo", "", "saveState", "g", "(LN1/j;Z)V", "entry", "e", "LN1/C;", "getNavigator", "()LN1/C;", "navigation-runtime_release"}, k = 1, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    private final class b extends E {

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final C<? extends r> navigator;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ m f9078h;

        /* JADX INFO: compiled from: NavController.kt */
        @p144kotlin.Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "a", "()V"}, k = 3, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0})
        static final class a extends AbstractC4450v implements Ka.a<G> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlin.j f9080b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f9081c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(kotlin.j jVar, boolean z10) {
                super(0);
                this.f9080b = jVar;
                this.f9081c = z10;
            }

            public final void a() {
                b.super.g(this.f9080b, this.f9081c);
            }

            @Override // Ka.a
            public /* bridge */ /* synthetic */ G invoke() {
                a();
                return G.f62060a;
            }
        }

        public b(m mVar, C<? extends r> navigator) {
            C4448t.f(navigator, "navigator");
            this.f9078h = mVar;
            this.navigator = navigator;
        }

        @Override // kotlin.E
        public kotlin.j a(r destination, Bundle arguments) {
            C4448t.f(destination, "destination");
            return kotlin.j.Companion.b(kotlin.j.INSTANCE, this.f9078h.getContext(), destination, arguments, this.f9078h.E(), this.f9078h.viewModel, null, null, 96, null);
        }

        @Override // kotlin.E
        public void e(kotlin.j entry) {
            kotlin.n nVar;
            C4448t.f(entry, "entry");
            boolean zA = C4448t.a(this.f9078h.entrySavedState.get(entry), Boolean.TRUE);
            super.e(entry);
            this.f9078h.entrySavedState.remove(entry);
            if (this.f9078h.x().contains(entry)) {
                if (getIsNavigating()) {
                    return;
                }
                this.f9078h.p0();
                this.f9078h._visibleEntries.a(this.f9078h.c0());
                return;
            }
            this.f9078h.o0(entry);
            if (entry.getLifecycle().getState().b(AbstractC2335h.b.CREATED)) {
                entry.l(AbstractC2335h.b.DESTROYED);
            }
            C4415i<kotlin.j> c4415iX = this.f9078h.x();
            if (c4415iX == null || !c4415iX.isEmpty()) {
                Iterator<kotlin.j> it = c4415iX.iterator();
                while (it.hasNext()) {
                    if (C4448t.a(it.next().getId(), entry.getId())) {
                    }
                }
                if (!zA && (nVar = this.f9078h.viewModel) != null) {
                    nVar.x(entry.getId());
                }
            } else if (!zA) {
                nVar.x(entry.getId());
            }
            this.f9078h.p0();
            this.f9078h._visibleEntries.a(this.f9078h.c0());
        }

        @Override // kotlin.E
        public void g(kotlin.j popUpTo, boolean saveState) {
            C4448t.f(popUpTo, "popUpTo");
            C cD = this.f9078h._navigatorProvider.d(popUpTo.getDestination().getNavigatorName());
            if (!C4448t.a(cD, this.navigator)) {
                Object obj = this.f9078h.navigatorState.get(cD);
                C4448t.c(obj);
                ((b) obj).g(popUpTo, saveState);
            } else {
                Ka.l lVar = this.f9078h.popFromBackStackHandler;
                if (lVar == null) {
                    this.f9078h.W(popUpTo, new a(popUpTo, saveState));
                } else {
                    lVar.invoke(popUpTo);
                    super.g(popUpTo, saveState);
                }
            }
        }

        @Override // kotlin.E
        public void h(kotlin.j backStackEntry) {
            C4448t.f(backStackEntry, "backStackEntry");
            C cD = this.f9078h._navigatorProvider.d(backStackEntry.getDestination().getNavigatorName());
            if (!C4448t.a(cD, this.navigator)) {
                Object obj = this.f9078h.navigatorState.get(cD);
                if (obj != null) {
                    ((b) obj).h(backStackEntry);
                    return;
                }
                throw new IllegalStateException(("NavigatorBackStack for " + backStackEntry.getDestination().getNavigatorName() + " should already be created").toString());
            }
            Ka.l lVar = this.f9078h.addToBackStackHandler;
            if (lVar != null) {
                lVar.invoke(backStackEntry);
                k(backStackEntry);
                return;
            }
            Log.i("NavController", "Ignoring add of destination " + backStackEntry.getDestination() + " outside of the call to navigate(). ");
        }

        public final void k(kotlin.j backStackEntry) {
            C4448t.f(backStackEntry, "backStackEntry");
            super.h(backStackEntry);
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LN1/m$c;", "", "LN1/m;", "controller", "LN1/r;", "destination", "Landroid/os/Bundle;", "arguments", "Lza/G;", "a", "(LN1/m;LN1/r;Landroid/os/Bundle;)V", "navigation-runtime_release"}, k = 1, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public interface c {
        void a(m controller, r destination, Bundle arguments);
    }

    /* JADX INFO: compiled from: NavController.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/content/Context;", "it", "a", "(Landroid/content/Context;)Landroid/content/Context;"}, k = 3, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class d extends AbstractC4450v implements Ka.l<Context, Context> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f9082a = new d();

        d() {
            super(1);
        }

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Context invoke(Context it) {
            C4448t.f(it, "it");
            if (it instanceof ContextWrapper) {
                return ((ContextWrapper) it).getBaseContext();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LN1/x;", "Lza/G;", "a", "(LN1/x;)V"}, k = 3, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class e extends AbstractC4450v implements Ka.l<x, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f9083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f9084b;

        /* JADX INFO: compiled from: NavController.kt */
        @p144kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LN1/c;", "Lza/G;", "a", "(LN1/c;)V"}, k = 3, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0})
        static final class a extends AbstractC4450v implements Ka.l<C1655c, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f9085a = new a();

            a() {
                super(1);
            }

            public final void a(C1655c anim) {
                C4448t.f(anim, "$this$anim");
                anim.e(0);
                anim.f(0);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(C1655c c1655c) {
                a(c1655c);
                return G.f62060a;
            }
        }

        /* JADX INFO: compiled from: NavController.kt */
        @p144kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LN1/F;", "Lza/G;", "a", "(LN1/F;)V"}, k = 3, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0})
        static final class b extends AbstractC4450v implements Ka.l<F, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f9086a = new b();

            b() {
                super(1);
            }

            public final void a(F popUpTo) {
                C4448t.f(popUpTo, "$this$popUpTo");
                popUpTo.c(true);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(F f10) {
                a(f10);
                return G.f62060a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(r rVar, m mVar) {
            super(1);
            this.f9083a = rVar;
            this.f9084b = mVar;
        }

        public final void a(x navOptions) {
            C4448t.f(navOptions, "$this$navOptions");
            navOptions.a(a.f9085a);
            r rVar = this.f9083a;
            if (rVar instanceof s) {
                Ta.j<r> jVarC = r.INSTANCE.c(rVar);
                m mVar = this.f9084b;
                for (r rVar2 : jVarC) {
                    r rVarB = mVar.B();
                    if (C4448t.a(rVar2, rVarB != null ? rVarB.getParent() : null)) {
                        return;
                    }
                }
                if (m.f9044H) {
                    navOptions.c(s.INSTANCE.a(this.f9084b.D()).getId(), b.f9086a);
                }
            }
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(x xVar) {
            a(xVar);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LN1/v;", "a", "()LN1/v;"}, k = 3, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class f extends AbstractC4450v implements a<v> {
        f() {
            super(0);
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final v invoke() {
            v vVar = m.this.inflater;
            return vVar == null ? new v(m.this.getContext(), m.this._navigatorProvider) : vVar;
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LN1/j;", "it", "Lza/G;", "a", "(LN1/j;)V"}, k = 3, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class g extends AbstractC4450v implements Ka.l<kotlin.j, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ K f9088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f9089b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r f9090c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Bundle f9091d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(K k10, m mVar, r rVar, Bundle bundle) {
            super(1);
            this.f9088a = k10;
            this.f9089b = mVar;
            this.f9090c = rVar;
            this.f9091d = bundle;
        }

        public final void a(kotlin.j it) {
            C4448t.f(it, "it");
            this.f9088a.f47254a = true;
            m.o(this.f9089b, this.f9090c, this.f9091d, it, null, 8, null);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(kotlin.j jVar) {
            a(jVar);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"N1/m$h", "Landroidx/activity/B;", "Lza/G;", "handleOnBackPressed", "()V", "navigation-runtime_release"}, k = 1, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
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
    @p144kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LN1/j;", "entry", "Lza/G;", "a", "(LN1/j;)V"}, k = 3, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class i extends AbstractC4450v implements Ka.l<kotlin.j, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ K f9093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ K f9094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f9095c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f9096d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C4415i<kotlin.k> f9097e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(K k10, K k11, m mVar, boolean z10, C4415i<kotlin.k> c4415i) {
            super(1);
            this.f9093a = k10;
            this.f9094b = k11;
            this.f9095c = mVar;
            this.f9096d = z10;
            this.f9097e = c4415i;
        }

        public final void a(kotlin.j entry) {
            C4448t.f(entry, "entry");
            this.f9093a.f47254a = true;
            this.f9094b.f47254a = true;
            this.f9095c.a0(entry, this.f9096d, this.f9097e);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(kotlin.j jVar) {
            a(jVar);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LN1/r;", "destination", "a", "(LN1/r;)LN1/r;"}, k = 3, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class j extends AbstractC4450v implements Ka.l<r, r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f9098a = new j();

        j() {
            super(1);
        }

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final r invoke(r destination) {
            C4448t.f(destination, "destination");
            s parent = destination.getParent();
            if (parent == null || parent.getStartDestId() != destination.getId()) {
                return null;
            }
            return destination.getParent();
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LN1/r;", "destination", "", "a", "(LN1/r;)Ljava/lang/Boolean;"}, k = 3, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class k extends AbstractC4450v implements Ka.l<r, Boolean> {
        k() {
            super(1);
        }

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(r destination) {
            C4448t.f(destination, "destination");
            return Boolean.valueOf(!m.this.backStackMap.containsKey(Integer.valueOf(destination.getId())));
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LN1/r;", "destination", "a", "(LN1/r;)LN1/r;"}, k = 3, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class l extends AbstractC4450v implements Ka.l<r, r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f9100a = new l();

        l() {
            super(1);
        }

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final r invoke(r destination) {
            C4448t.f(destination, "destination");
            s parent = destination.getParent();
            if (parent == null || parent.getStartDestId() != destination.getId()) {
                return null;
            }
            return destination.getParent();
        }
    }

    /* JADX INFO: renamed from: N1.m$m, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NavController.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LN1/r;", "destination", "", "a", "(LN1/r;)Ljava/lang/Boolean;"}, k = 3, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class C0090m extends AbstractC4450v implements Ka.l<r, Boolean> {
        C0090m() {
            super(1);
        }

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(r destination) {
            C4448t.f(destination, "destination");
            return Boolean.valueOf(!m.this.backStackMap.containsKey(Integer.valueOf(destination.getId())));
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class n extends AbstractC4450v implements Ka.l<String, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f9102a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(String str) {
            super(1);
            this.f9102a = str;
        }

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(String str) {
            return Boolean.valueOf(C4448t.a(str, this.f9102a));
        }
    }

    /* JADX INFO: compiled from: NavController.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LN1/j;", "entry", "Lza/G;", "a", "(LN1/j;)V"}, k = 3, mv = {1, p314y0.e.STRING_SET_FIELD_NUMBER, 0})
    static final class o extends AbstractC4450v implements Ka.l<kotlin.j, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ K f9103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<kotlin.j> f9104b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ M f9105c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ m f9106d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Bundle f9107e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(K k10, List<kotlin.j> list, M m10, m mVar, Bundle bundle) {
            super(1);
            this.f9103a = k10;
            this.f9104b = list;
            this.f9105c = m10;
            this.f9106d = mVar;
            this.f9107e = bundle;
        }

        public final void a(kotlin.j entry) {
            List<kotlin.j> listK;
            C4448t.f(entry, "entry");
            this.f9103a.f47254a = true;
            int iIndexOf = this.f9104b.indexOf(entry);
            if (iIndexOf != -1) {
                int i10 = iIndexOf + 1;
                listK = this.f9104b.subList(this.f9105c.f47256a, i10);
                this.f9105c.f47256a = i10;
            } else {
                listK = C4423q.k();
            }
            this.f9106d.n(entry.getDestination(), this.f9107e, entry, listK);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(kotlin.j jVar) {
            a(jVar);
            return G.f62060a;
        }
    }

    public m(Context context) {
        C4448t.f(context, "context");
        this.context = context;
        for (Object obj : Ta.m.p(context, d.f9082a)) {
            if (((Context) obj) instanceof Activity) {
                this.activity = (Activity) obj;
                this.backQueue = new C4415i<>();
                p<List<kotlin.j>> pVarA = z.a(C4423q.k());
                this._visibleEntries = pVarA;
                this.visibleEntries = p012ab.f.b(pVarA);
                this.childToParentEntries = new LinkedHashMap();
                this.parentToChildCount = new LinkedHashMap();
                this.backStackMap = new LinkedHashMap();
                this.backStackStates = new LinkedHashMap();
                this.onDestinationChangedListeners = new CopyOnWriteArrayList<>();
                this.hostLifecycleState = AbstractC2335h.b.INITIALIZED;
                this.lifecycleObserver = new InterfaceC2338k() { // from class: N1.l
                    @Override // androidx.p013lifecycle.InterfaceC2338k
                    public final void h(InterfaceC2340m interfaceC2340m, AbstractC2335h.a aVar) {
                        m.J(this.f9042a, interfaceC2340m, aVar);
                    }
                };
                this.onBackPressedCallback = new h();
                this.enableOnBackPressedCallback = true;
                this._navigatorProvider = new D();
                this.navigatorState = new LinkedHashMap();
                this.entrySavedState = new LinkedHashMap();
                D d10 = this._navigatorProvider;
                d10.b(new t(d10));
                this._navigatorProvider.b(new C1654b(this.context));
                this.backStackEntriesToDispatch = new ArrayList();
                this.navInflater = p337za.l.a(new f());
                p012ab.o<kotlin.j> oVarB = v.b(1, 0, Za.a.DROP_OLDEST, 2, null);
                this._currentBackStackEntryFlow = oVarB;
                this.currentBackStackEntryFlow = p012ab.f.a(oVarB);
            }
        }
        obj = null;
        this.activity = (Activity) obj;
        this.backQueue = new C4415i<>();
        p<List<kotlin.j>> pVarA2 = z.a(C4423q.k());
        this._visibleEntries = pVarA2;
        this.visibleEntries = p012ab.f.b(pVarA2);
        this.childToParentEntries = new LinkedHashMap();
        this.parentToChildCount = new LinkedHashMap();
        this.backStackMap = new LinkedHashMap();
        this.backStackStates = new LinkedHashMap();
        this.onDestinationChangedListeners = new CopyOnWriteArrayList<>();
        this.hostLifecycleState = AbstractC2335h.b.INITIALIZED;
        this.lifecycleObserver = new InterfaceC2338k() { // from class: N1.l
            @Override // androidx.p013lifecycle.InterfaceC2338k
            public final void h(InterfaceC2340m interfaceC2340m, AbstractC2335h.a aVar) {
                m.J(this.f9042a, interfaceC2340m, aVar);
            }
        };
        this.onBackPressedCallback = new h();
        this.enableOnBackPressedCallback = true;
        this._navigatorProvider = new D();
        this.navigatorState = new LinkedHashMap();
        this.entrySavedState = new LinkedHashMap();
        D d11 = this._navigatorProvider;
        d11.b(new t(d11));
        this._navigatorProvider.b(new C1654b(this.context));
        this.backStackEntriesToDispatch = new ArrayList();
        this.navInflater = p337za.l.a(new f());
        p012ab.o<kotlin.j> oVarB2 = v.b(1, 0, Za.a.DROP_OLDEST, 2, null);
        this._currentBackStackEntryFlow = oVarB2;
        this.currentBackStackEntryFlow = p012ab.f.a(oVarB2);
    }

    private final int C() {
        C4415i<kotlin.j> c4415iX = x();
        int i10 = 0;
        if (c4415iX != null && c4415iX.isEmpty()) {
            return 0;
        }
        Iterator<kotlin.j> it = c4415iX.iterator();
        while (it.hasNext()) {
            if (!(it.next().getDestination() instanceof s) && (i10 = i10 + 1) < 0) {
                C4423q.t();
            }
        }
        return i10;
    }

    private final List<kotlin.j> I(C4415i<kotlin.k> backStackState) {
        r rVarD;
        ArrayList arrayList = new ArrayList();
        kotlin.j jVarS = x().s();
        if (jVarS == null || (rVarD = jVarS.getDestination()) == null) {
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
    public static final void J(m this$0, InterfaceC2340m interfaceC2340m, AbstractC2335h.a event) {
        C4448t.f(this$0, "this$0");
        C4448t.f(interfaceC2340m, "<anonymous parameter 0>");
        C4448t.f(event, "event");
        AbstractC2335h.b bVarB = event.b();
        C4448t.e(bVarB, "event.targetState");
        this$0.hostLifecycleState = bVarB;
        if (this$0._graph != null) {
            Iterator<kotlin.j> it = this$0.x().iterator();
            while (it.hasNext()) {
                it.next().i(event);
            }
        }
    }

    private final void K(kotlin.j child, kotlin.j parent) {
        this.childToParentEntries.put(child, parent);
        if (this.parentToChildCount.get(parent) == null) {
            this.parentToChildCount.put(parent, new AtomicInteger(0));
        }
        AtomicInteger atomicInteger = this.parentToChildCount.get(parent);
        C4448t.c(atomicInteger);
        atomicInteger.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0102 A[LOOP:1: B:35:0x00fc->B:37:0x0102, LOOP_END] */
    private final void P(r node, Bundle args, w navOptions, C.a navigatorExtras) {
        boolean z10;
        r destination;
        Iterator<T> it;
        Iterator<T> it2 = this.navigatorState.values().iterator();
        while (true) {
            z10 = true;
            if (!it2.hasNext()) {
                break;
            } else {
                ((b) it2.next()).i(true);
            }
        }
        K k10 = new K();
        boolean zY = (navOptions == null || navOptions.getPopUpToId() == -1) ? false : Y(navOptions.getPopUpToId(), navOptions.getPopUpToInclusive(), navOptions.getPopUpToSaveState());
        Bundle bundleH = node.h(args);
        if (navOptions == null || !navOptions.getRestoreState() || !this.backStackMap.containsKey(Integer.valueOf(node.getId()))) {
            kotlin.j jVarA = A();
            C<? extends r> cD = this._navigatorProvider.d(node.getNavigatorName());
            if (navOptions == null || !navOptions.getSingleTop() || jVarA == null || (destination = jVarA.getDestination()) == null || node.getId() != destination.getId()) {
                Q(cD, C4423q.e(kotlin.j.Companion.b(kotlin.j.INSTANCE, this.context, node, bundleH, E(), this.viewModel, null, null, 96, null)), navOptions, navigatorExtras, new g(k10, this, node, bundleH));
            } else {
                o0(x().removeLast());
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
            if (!zY || k10.f47254a || z10) {
                s();
            } else {
                p0();
                return;
            }
        }
        k10.f47254a = e0(node.getId(), bundleH, navOptions, navigatorExtras);
        z10 = false;
        q0();
        it = this.navigatorState.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).i(false);
        }
        if (zY) {
        }
        s();
    }

    private final void Q(C<? extends r> c10, List<kotlin.j> list, w wVar, C.a aVar, Ka.l<? super kotlin.j, G> lVar) {
        this.addToBackStackHandler = lVar;
        c10.e(list, wVar, aVar);
        this.addToBackStackHandler = null;
    }

    private final void S(Bundle startDestinationArgs) {
        Activity activity;
        ArrayList<String> stringArrayList;
        Bundle bundle = this.navigatorStateToRestore;
        if (bundle != null && (stringArrayList = bundle.getStringArrayList("android-support-nav:controller:navigatorState:names")) != null) {
            for (String name : stringArrayList) {
                D d10 = this._navigatorProvider;
                C4448t.e(name, "name");
                C cD = d10.d(name);
                Bundle bundle2 = bundle.getBundle(name);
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
        for (C<? extends r> c10 : arrayList) {
            Map<C<? extends r>, b> map2 = this.navigatorState;
            b bVar2 = map2.get(c10);
            if (bVar2 == null) {
                bVar2 = new b(this, c10);
                map2.put(c10, bVar2);
            }
            c10.f(bVar2);
        }
        if (this._graph == null || !x().isEmpty()) {
            s();
            return;
        }
        if (!this.deepLinkHandled && (activity = this.activity) != null) {
            C4448t.c(activity);
            if (H(activity.getIntent())) {
                return;
            }
        }
        s sVar = this._graph;
        C4448t.c(sVar);
        P(sVar, startDestinationArgs, null, null);
    }

    private final void X(C<? extends r> c10, kotlin.j jVar, boolean z10, Ka.l<? super kotlin.j, G> lVar) {
        this.popFromBackStackHandler = lVar;
        c10.j(jVar, z10);
        this.popFromBackStackHandler = null;
    }

    private final boolean Y(int destinationId, boolean inclusive, boolean saveState) {
        r destination;
        m mVar;
        boolean z10;
        if (x().isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = C4423q.M0(x()).iterator();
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
        K k10 = new K();
        C4415i<kotlin.k> c4415i = new C4415i<>();
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                mVar = this;
                z10 = saveState;
                break;
            }
            C<? extends r> c10 = (C) it2.next();
            K k11 = new K();
            mVar = this;
            z10 = saveState;
            mVar.X(c10, this.x().last(), z10, new i(k11, k10, mVar, z10, c4415i));
            if (!k11.f47254a) {
                break;
            }
            this = mVar;
            saveState = z10;
        }
        if (z10) {
            if (!inclusive) {
                for (r rVar : Ta.m.O(Ta.m.p(destination, j.f9098a), mVar.new k())) {
                    Map<Integer, String> map = mVar.backStackMap;
                    Integer numValueOf = Integer.valueOf(rVar.getId());
                    kotlin.k kVarK = c4415i.k();
                    map.put(numValueOf, kVarK != null ? kVarK.getId() : null);
                }
            }
            if (!c4415i.isEmpty()) {
                kotlin.k kVarFirst = c4415i.first();
                Iterator it3 = Ta.m.O(Ta.m.p(mVar.u(kVarFirst.getDestinationId()), l.f9100a), mVar.new C0090m()).iterator();
                while (it3.hasNext()) {
                    mVar.backStackMap.put(Integer.valueOf(((r) it3.next()).getId()), kVarFirst.getId());
                }
                mVar.backStackStates.put(kVarFirst.getId(), c4415i);
            }
        }
        mVar.q0();
        return k10.f47254a;
    }

    static /* synthetic */ boolean Z(m mVar, int i10, boolean z10, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStackInternal");
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return mVar.Y(i10, z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0(kotlin.j popUpTo, boolean saveState, C4415i<kotlin.k> savedState) {
        kotlin.n nVar;
        x<Set<kotlin.j>> xVarC;
        Set<kotlin.j> value;
        kotlin.j jVarLast = x().last();
        if (!C4448t.a(jVarLast, popUpTo)) {
            throw new IllegalStateException(("Attempted to pop " + popUpTo.getDestination() + ", which is not the top of the back stack (" + jVarLast.getDestination() + ')').toString());
        }
        x().removeLast();
        b bVar = this.navigatorState.get(get_navigatorProvider().d(jVarLast.getDestination().getNavigatorName()));
        boolean z10 = true;
        if ((bVar == null || (xVarC = bVar.c()) == null || (value = xVarC.getValue()) == null || !value.contains(jVarLast)) && !this.parentToChildCount.containsKey(jVarLast)) {
            z10 = false;
        }
        AbstractC2335h.b state = jVarLast.getLifecycle().getState();
        AbstractC2335h.b bVar2 = AbstractC2335h.b.CREATED;
        if (state.b(bVar2)) {
            if (saveState) {
                jVarLast.l(bVar2);
                savedState.addFirst(new kotlin.k(jVarLast));
            }
            if (z10) {
                jVarLast.l(bVar2);
            } else {
                jVarLast.l(AbstractC2335h.b.DESTROYED);
                o0(jVarLast);
            }
        }
        if (saveState || z10 || (nVar = this.viewModel) == null) {
            return;
        }
        nVar.x(jVarLast.getId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void b0(m mVar, kotlin.j jVar, boolean z10, C4415i c4415i, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popEntryFromBackStack");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            c4415i = new C4415i();
        }
        mVar.a0(jVar, z10, c4415i);
    }

    private final boolean e0(int id, Bundle args, w navOptions, C.a navigatorExtras) {
        kotlin.j jVar;
        r destination;
        if (!this.backStackMap.containsKey(Integer.valueOf(id))) {
            return false;
        }
        String str = this.backStackMap.get(Integer.valueOf(id));
        C4423q.G(this.backStackMap.values(), new n(str));
        List<kotlin.j> listI = I((C4415i) V.d(this.backStackStates).remove(str));
        ArrayList<List<kotlin.j>> arrayList = new ArrayList();
        ArrayList<kotlin.j> arrayList2 = new ArrayList();
        for (Object obj : listI) {
            if (!(((kotlin.j) obj).getDestination() instanceof s)) {
                arrayList2.add(obj);
            }
        }
        for (kotlin.j jVar2 : arrayList2) {
            List list = (List) C4423q.z0(arrayList);
            if (C4448t.a((list == null || (jVar = (kotlin.j) C4423q.x0(list)) == null || (destination = jVar.getDestination()) == null) ? null : destination.getNavigatorName(), jVar2.getDestination().getNavigatorName())) {
                list.add(jVar2);
            } else {
                arrayList.add(C4423q.q(jVar2));
            }
        }
        K k10 = new K();
        for (List<kotlin.j> list2 : arrayList) {
            m mVar = this;
            Bundle bundle = args;
            mVar.Q(this._navigatorProvider.d(((kotlin.j) C4423q.l0(list2)).getDestination().getNavigatorName()), list2, navOptions, navigatorExtras, new o(k10, listI, new M(), mVar, bundle));
            args = bundle;
            this = mVar;
        }
        return k10.f47254a;
    }

    private final boolean m0() {
        int i10 = 0;
        if (!this.deepLinkHandled) {
            return false;
        }
        Activity activity = this.activity;
        C4448t.c(activity);
        Intent intent = activity.getIntent();
        Bundle extras = intent.getExtras();
        C4448t.c(extras);
        int[] intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
        C4448t.c(intArray);
        List<Integer> listS0 = C4416j.s0(intArray);
        ArrayList parcelableArrayList = extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
        int iIntValue = ((Number) C4423q.J(listS0)).intValue();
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
        Bundle bundleA = p106i0.d.a(w.a("android-support-nav:controller:deepLinkIntent", intent));
        Bundle bundle = extras.getBundle("android-support-nav:controller:deepLinkExtras");
        if (bundle != null) {
            bundleA.putAll(bundle);
        }
        pVarR.e(bundleA);
        for (Object obj : listS0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C4423q.u();
            }
            pVarR.a(((Number) obj).intValue(), parcelableArrayList != null ? (Bundle) parcelableArrayList.get(i10) : null);
            i10 = i11;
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
        C4415i<kotlin.j> c4415i;
        r destination;
        List<kotlin.j> list;
        s sVar;
        kotlin.j jVarPrevious;
        kotlin.j jVarPrevious2;
        List<kotlin.j> list2 = restoredEntries;
        r destination2 = backStackEntry.getDestination();
        if (destination2 instanceof InterfaceC1656d) {
            mVar = this;
            break;
        }
        do {
            if (x().isEmpty() || !(x().last().getDestination() instanceof InterfaceC1656d)) {
                mVar = this;
                break;
            }
            mVar = this;
        } while (Z(mVar, x().last().getDestination().getId(), true, false, 4, null));
        C4415i c4415i2 = new C4415i();
        kotlin.j jVar = null;
        if (node instanceof s) {
            r rVar = destination2;
            while (true) {
                C4448t.c(rVar);
                s parent = rVar.getParent();
                if (parent != null) {
                    ListIterator<kotlin.j> listIterator = list2.listIterator(list2.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            jVarPrevious2 = null;
                            break;
                        }
                        jVarPrevious2 = listIterator.previous();
                    } while (!C4448t.a(jVarPrevious2.getDestination(), parent));
                    kotlin.j jVarB = jVarPrevious2;
                    if (jVarB == null) {
                        bundle = finalArgs;
                        destination = destination2;
                        jVarB = kotlin.j.Companion.b(kotlin.j.INSTANCE, mVar.context, parent, bundle, mVar.E(), mVar.viewModel, null, null, 96, null);
                    } else {
                        bundle = finalArgs;
                        destination = destination2;
                    }
                    c4415i2.addFirst(jVarB);
                    if (mVar.x().isEmpty() || mVar.x().last().getDestination() != parent) {
                        list = restoredEntries;
                        c4415i = c4415i2;
                    } else {
                        list = restoredEntries;
                        c4415i = c4415i2;
                        b0(mVar, mVar.x().last(), false, null, 6, null);
                    }
                } else {
                    bundle = finalArgs;
                    c4415i = c4415i2;
                    destination = destination2;
                    list = list2;
                }
                if (parent == null || parent == node) {
                    break;
                }
                list2 = list;
                rVar = parent;
                c4415i2 = c4415i;
                destination2 = destination;
            }
        } else {
            bundle = finalArgs;
            c4415i = c4415i2;
            destination = destination2;
            list = list2;
            backStackEntry = backStackEntry;
        }
        r destination3 = c4415i.isEmpty() ? destination : ((kotlin.j) c4415i.first()).getDestination();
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
                } while (!C4448t.a(jVarPrevious.getDestination(), parent2));
                kotlin.j jVarB2 = jVarPrevious;
                if (jVarB2 == null) {
                    sVar = parent2;
                    jVarB2 = kotlin.j.Companion.b(kotlin.j.INSTANCE, mVar.context, sVar, parent2.h(bundle), mVar.E(), mVar.viewModel, null, null, 96, null);
                } else {
                    sVar = parent2;
                }
                c4415i.addFirst(jVarB2);
            } else {
                sVar = parent2;
            }
            destination3 = sVar;
        }
        if (!c4415i.isEmpty()) {
            destination = ((kotlin.j) c4415i.last()).getDestination();
        }
        while (!mVar.x().isEmpty() && (mVar.x().last().getDestination() instanceof s) && ((s) mVar.x().last().getDestination()).M(destination.getId(), false) == null) {
            b0(mVar, mVar.x().last(), false, null, 6, null);
        }
        kotlin.j jVarK = mVar.x().k();
        if (jVarK == null) {
            jVarK = (kotlin.j) c4415i.k();
        }
        if (!C4448t.a(jVarK != null ? jVarK.getDestination() : null, mVar._graph)) {
            ListIterator<kotlin.j> listIterator3 = list.listIterator(list.size());
            while (listIterator3.hasPrevious()) {
                kotlin.j jVarPrevious3 = listIterator3.previous();
                r destination4 = jVarPrevious3.getDestination();
                s sVar2 = mVar._graph;
                C4448t.c(sVar2);
                if (C4448t.a(destination4, sVar2)) {
                    jVar = jVarPrevious3;
                    break;
                }
            }
            kotlin.j jVarB3 = jVar;
            if (jVarB3 == null) {
                kotlin.j.Companion companion = kotlin.j.INSTANCE;
                Context context = mVar.context;
                s sVar3 = mVar._graph;
                C4448t.c(sVar3);
                s sVar4 = mVar._graph;
                C4448t.c(sVar4);
                jVarB3 = kotlin.j.Companion.b(companion, context, sVar3, sVar4.h(bundle), mVar.E(), mVar.viewModel, null, null, 96, null);
            }
            c4415i.addFirst(jVarB3);
        }
        for (kotlin.j jVar2 : c4415i) {
            b bVar = mVar.navigatorState.get(mVar._navigatorProvider.d(jVar2.getDestination().getNavigatorName()));
            if (bVar == null) {
                throw new IllegalStateException(("NavigatorBackStack for " + node.getNavigatorName() + " should already be created").toString());
            }
            bVar.k(jVar2);
        }
        mVar.x().addAll(c4415i);
        mVar.x().add(backStackEntry);
        for (kotlin.j jVar3 : C4423q.K0(c4415i, backStackEntry)) {
            s parent3 = jVar3.getDestination().getParent();
            if (parent3 != null) {
                mVar.K(jVar3, mVar.y(parent3.getId()));
            }
        }
    }

    private final boolean n0() {
        r rVarB = B();
        C4448t.c(rVarB);
        int id = rVarB.getId();
        for (s parent = rVarB.getParent(); parent != null; parent = parent.getParent()) {
            if (parent.getStartDestId() != id) {
                Bundle bundle = new Bundle();
                Activity activity = this.activity;
                if (activity != null) {
                    C4448t.c(activity);
                    if (activity.getIntent() != null) {
                        Activity activity2 = this.activity;
                        C4448t.c(activity2);
                        if (activity2.getIntent().getData() != null) {
                            Activity activity3 = this.activity;
                            C4448t.c(activity3);
                            bundle.putParcelable("android-support-nav:controller:deepLinkIntent", activity3.getIntent());
                            s sVar = this._graph;
                            C4448t.c(sVar);
                            Activity activity4 = this.activity;
                            C4448t.c(activity4);
                            Intent intent = activity4.getIntent();
                            C4448t.e(intent, "activity!!.intent");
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
    static /* synthetic */ void o(m mVar, r rVar, Bundle bundle, kotlin.j jVar, List list, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addEntryToBackStack");
        }
        if ((i10 & 8) != 0) {
            list = C4423q.k();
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
        boolean z10;
        B b10 = this.onBackPressedCallback;
        if (this.enableOnBackPressedCallback) {
            z10 = C() > 1;
        }
        b10.setEnabled(z10);
    }

    private final boolean s() {
        while (!x().isEmpty() && (x().last().getDestination() instanceof s)) {
            b0(this, x().last(), false, null, 6, null);
        }
        kotlin.j jVarS = x().s();
        if (jVarS != null) {
            this.backStackEntriesToDispatch.add(jVarS);
        }
        this.dispatchReentrantCount++;
        p0();
        int i10 = this.dispatchReentrantCount - 1;
        this.dispatchReentrantCount = i10;
        if (i10 == 0) {
            List<kotlin.j> listE1 = C4423q.e1(this.backStackEntriesToDispatch);
            this.backStackEntriesToDispatch.clear();
            for (kotlin.j jVar : listE1) {
                Iterator<c> it = this.onDestinationChangedListeners.iterator();
                while (it.hasNext()) {
                    it.next().a(this, jVar.getDestination(), jVar.getArguments());
                }
                this._currentBackStackEntryFlow.a(jVar);
            }
            this._visibleEntries.a(c0());
        }
        return jVarS != null;
    }

    private final r v(r rVar, int i10) {
        s parent;
        if (rVar.getId() == i10) {
            return rVar;
        }
        if (rVar instanceof s) {
            parent = (s) rVar;
        } else {
            parent = rVar.getParent();
            C4448t.c(parent);
        }
        return parent.K(i10);
    }

    private final String w(int[] deepLink) {
        s sVar;
        s sVar2 = this._graph;
        int length = deepLink.length;
        int i10 = 0;
        while (true) {
            r rVarK = null;
            if (i10 >= length) {
                return null;
            }
            int i11 = deepLink[i10];
            if (i10 == 0) {
                s sVar3 = this._graph;
                C4448t.c(sVar3);
                if (sVar3.getId() == i11) {
                    rVarK = this._graph;
                }
            } else {
                C4448t.c(sVar2);
                rVarK = sVar2.K(i11);
            }
            if (rVarK == null) {
                return r.INSTANCE.b(this.context, i11);
            }
            if (i10 != deepLink.length - 1 && (rVarK instanceof s)) {
                while (true) {
                    sVar = (s) rVarK;
                    C4448t.c(sVar);
                    if (!(sVar.K(sVar.getStartDestId()) instanceof s)) {
                        break;
                    }
                    rVarK = sVar.K(sVar.getStartDestId());
                }
                sVar2 = sVar;
            }
            i10++;
        }
    }

    public kotlin.j A() {
        return x().s();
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

    public final AbstractC2335h.b E() {
        return this.lifecycleOwner == null ? AbstractC2335h.b.CREATED : this.hostLifecycleState;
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
        int i10 = 0;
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
            C4448t.c(sVar2);
            r.b bVarX = sVar2.x(new q(intent));
            if (bVarX != null) {
                r destination = bVarX.getDestination();
                int[] iArrJ = r.j(destination, null, 1, null);
                Bundle bundleH = destination.h(bVarX.getMatchingArgs());
                if (bundleH != null) {
                    bundle2.putAll(bundleH);
                }
                iArr = iArrJ;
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
        for (int i11 = 0; i11 < length; i11++) {
            Bundle bundle4 = new Bundle();
            bundle4.putAll(bundle2);
            if (parcelableArrayList != null && (bundle = (Bundle) parcelableArrayList.get(i11)) != null) {
                bundle4.putAll(bundle);
            }
            bundleArr[i11] = bundle4;
        }
        int flags = intent.getFlags();
        int i12 = 268435456 & flags;
        if (i12 != 0 && (flags & 32768) == 0) {
            intent.addFlags(32768);
            androidx.core.app.v vVarD = androidx.core.app.v.i(this.context).d(intent);
            C4448t.e(vVarD, "create(context)\n        …ntWithParentStack(intent)");
            vVarD.n();
            Activity activity = this.activity;
            if (activity != null) {
                activity.finish();
                activity.overridePendingTransition(0, 0);
            }
            return true;
        }
        if (i12 != 0) {
            if (!x().isEmpty()) {
                s sVar3 = this._graph;
                C4448t.c(sVar3);
                Z(this, sVar3.getId(), true, false, 4, null);
            }
            while (i10 < iArr.length) {
                int i13 = iArr[i10];
                int i14 = i10 + 1;
                Bundle bundle5 = bundleArr[i10];
                r rVarU = u(i13);
                if (rVarU == null) {
                    throw new IllegalStateException("Deep Linking failed: destination " + r.INSTANCE.b(this.context, i13) + " cannot be found from the current destination " + B());
                }
                P(rVarU, bundle5, Function1.a(new e(rVarU, this)), null);
                i10 = i14;
            }
            return true;
        }
        s sVar4 = this._graph;
        int length2 = iArr.length;
        for (int i15 = 0; i15 < length2; i15++) {
            int i16 = iArr[i15];
            Bundle bundle6 = bundleArr[i15];
            if (i15 == 0) {
                rVarK = this._graph;
            } else {
                C4448t.c(sVar4);
                rVarK = sVar4.K(i16);
            }
            if (rVarK == null) {
                throw new IllegalStateException("Deep Linking failed: destination " + r.INSTANCE.b(this.context, i16) + " cannot be found in graph " + sVar4);
            }
            if (i15 == iArr.length - 1) {
                w.a aVar = new w.a();
                s sVar5 = this._graph;
                C4448t.c(sVar5);
                P(rVarK, bundle6, w.a.i(aVar, sVar5.getId(), true, false, 4, null).b(0).c(0).a(), null);
            } else if (rVarK instanceof s) {
                while (true) {
                    sVar = (s) rVarK;
                    C4448t.c(sVar);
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
        r destination = x().isEmpty() ? this._graph : x().last().getDestination();
        if (destination == null) {
            throw new IllegalStateException("no current navigation node");
        }
        C1657e c1657eK = destination.k(resId);
        Bundle bundle = null;
        if (c1657eK != null) {
            if (navOptions == null) {
                navOptions = c1657eK.getNavOptions();
            }
            destinationId = c1657eK.getDestinationId();
            Bundle defaultArguments = c1657eK.getDefaultArguments();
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
        if (c1657eK == null) {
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
        C4448t.c(rVarB);
        return U(rVarB.getId(), true);
    }

    public boolean U(int destinationId, boolean inclusive) {
        return V(destinationId, inclusive, false);
    }

    public boolean V(int destinationId, boolean inclusive, boolean saveState) {
        return Y(destinationId, inclusive, saveState) && s();
    }

    public final void W(kotlin.j popUpTo, a<G> onComplete) {
        C4448t.f(popUpTo, "popUpTo");
        C4448t.f(onComplete, "onComplete");
        int iIndexOf = x().indexOf(popUpTo);
        if (iIndexOf < 0) {
            Log.i("NavController", "Ignoring pop of " + popUpTo + " as it was not found on the current back stack");
            return;
        }
        int i10 = iIndexOf + 1;
        if (i10 != x().size()) {
            Y(x().get(i10).getDestination().getId(), true, false);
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
            Set<kotlin.j> value = ((b) it.next()).c().getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : value) {
                kotlin.j jVar = (kotlin.j) obj;
                if (!arrayList.contains(jVar) && !jVar.getMaxLifecycle().b(AbstractC2335h.b.STARTED)) {
                    arrayList2.add(obj);
                }
            }
            C4423q.B(arrayList, arrayList2);
        }
        C4415i<kotlin.j> c4415iX = x();
        ArrayList arrayList3 = new ArrayList();
        for (kotlin.j jVar2 : c4415iX) {
            kotlin.j jVar3 = jVar2;
            if (!arrayList.contains(jVar3) && jVar3.getMaxLifecycle().b(AbstractC2335h.b.STARTED)) {
                arrayList3.add(jVar2);
            }
        }
        C4423q.B(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!(((kotlin.j) obj2).getDestination() instanceof s)) {
                arrayList4.add(obj2);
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
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                this.backStackMap.put(Integer.valueOf(intArray[i10]), stringArrayList.get(i11));
                i10++;
                i11++;
            }
        }
        ArrayList<String> stringArrayList2 = navState.getStringArrayList("android-support-nav:controller:backStackStates");
        if (stringArrayList2 != null) {
            for (String id : stringArrayList2) {
                Parcelable[] parcelableArray = navState.getParcelableArray("android-support-nav:controller:backStackStates:" + id);
                if (parcelableArray != null) {
                    Map<String, C4415i<kotlin.k>> map = this.backStackStates;
                    C4448t.e(id, "id");
                    C4415i<kotlin.k> c4415i = new C4415i<>(parcelableArray.length);
                    Iterator itA = C4432c.a(parcelableArray);
                    while (itA.hasNext()) {
                        Parcelable parcelable = (Parcelable) itA.next();
                        if (parcelable == null) {
                            throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                        }
                        c4415i.add((kotlin.k) parcelable);
                    }
                    map.put(id, c4415i);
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
            Iterator<kotlin.j> it = x().iterator();
            int i10 = 0;
            while (it.hasNext()) {
                parcelableArr[i10] = new kotlin.k(it.next());
                i10++;
            }
            bundle.putParcelableArray("android-support-nav:controller:backStack", parcelableArr);
        }
        if (!this.backStackMap.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            int[] iArr = new int[this.backStackMap.size()];
            ArrayList<String> arrayList2 = new ArrayList<>();
            int i11 = 0;
            for (Map.Entry<Integer, String> entry2 : this.backStackMap.entrySet()) {
                int iIntValue = entry2.getKey().intValue();
                String value = entry2.getValue();
                iArr[i11] = iIntValue;
                arrayList2.add(value);
                i11++;
            }
            bundle.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
            bundle.putStringArrayList("android-support-nav:controller:backStackIds", arrayList2);
        }
        if (!this.backStackStates.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            ArrayList<String> arrayList3 = new ArrayList<>();
            for (Map.Entry<String, C4415i<kotlin.k>> entry3 : this.backStackStates.entrySet()) {
                String key2 = entry3.getKey();
                C4415i<kotlin.k> value2 = entry3.getValue();
                arrayList3.add(key2);
                Parcelable[] parcelableArr2 = new Parcelable[value2.size()];
                int i12 = 0;
                for (kotlin.k kVar : value2) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        C4423q.u();
                    }
                    parcelableArr2[i12] = kVar;
                    i12 = i13;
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
        C4448t.f(graph, "graph");
        if (!C4448t.a(this._graph, graph)) {
            s sVar = this._graph;
            if (sVar != null) {
                for (Integer id : new ArrayList(this.backStackMap.keySet())) {
                    C4448t.e(id, "id");
                    q(id.intValue());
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
        int iR = graph.Q().r();
        for (int i10 = 0; i10 < iR; i10++) {
            r newDestination = graph.Q().s(i10);
            s sVar2 = this._graph;
            C4448t.c(sVar2);
            sVar2.Q().q(i10, newDestination);
            C4415i<kotlin.j> c4415iX = x();
            ArrayList<kotlin.j> arrayList = new ArrayList();
            for (kotlin.j jVar : c4415iX) {
                kotlin.j jVar2 = jVar;
                if (newDestination != null && jVar2.getDestination().getId() == newDestination.getId()) {
                    arrayList.add(jVar);
                }
            }
            for (kotlin.j jVar3 : arrayList) {
                C4448t.e(newDestination, "newDestination");
                jVar3.k(newDestination);
            }
        }
    }

    public void j0(InterfaceC2340m owner) {
        AbstractC2335h lifecycle;
        C4448t.f(owner, "owner");
        if (C4448t.a(owner, this.lifecycleOwner)) {
            return;
        }
        InterfaceC2340m interfaceC2340m = this.lifecycleOwner;
        if (interfaceC2340m != null && (lifecycle = interfaceC2340m.getLifecycle()) != null) {
            lifecycle.c(this.lifecycleObserver);
        }
        this.lifecycleOwner = owner;
        owner.getLifecycle().a(this.lifecycleObserver);
    }

    public void k0(OnBackPressedDispatcher dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        if (C4448t.a(dispatcher, this.onBackPressedDispatcher)) {
            return;
        }
        InterfaceC2340m interfaceC2340m = this.lifecycleOwner;
        if (interfaceC2340m == null) {
            throw new IllegalStateException("You must call setLifecycleOwner() before calling setOnBackPressedDispatcher()");
        }
        this.onBackPressedCallback.remove();
        this.onBackPressedDispatcher = dispatcher;
        dispatcher.i(interfaceC2340m, this.onBackPressedCallback);
        AbstractC2335h lifecycle = interfaceC2340m.getLifecycle();
        lifecycle.c(this.lifecycleObserver);
        lifecycle.a(this.lifecycleObserver);
    }

    public void l0(androidx.p013lifecycle.M viewModelStore) {
        C4448t.f(viewModelStore, "viewModelStore");
        kotlin.n nVar = this.viewModel;
        kotlin.n.Companion bVar = kotlin.n.INSTANCE;
        if (C4448t.a(nVar, bVar.a(viewModelStore))) {
            return;
        }
        if (!x().isEmpty()) {
            throw new IllegalStateException("ViewModelStore should be set before setGraph call");
        }
        this.viewModel = bVar.a(viewModelStore);
    }

    public final kotlin.j o0(kotlin.j child) {
        C4448t.f(child, "child");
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
        C4448t.f(listener, "listener");
        this.onDestinationChangedListeners.add(listener);
        if (x().isEmpty()) {
            return;
        }
        kotlin.j jVarLast = x().last();
        listener.a(this, jVarLast.getDestination(), jVarLast.getArguments());
    }

    public final void p0() {
        r parent;
        AtomicInteger atomicInteger;
        x<Set<kotlin.j>> xVarC;
        Set<kotlin.j> value;
        List<kotlin.j> listE1 = C4423q.e1(x());
        if (listE1.isEmpty()) {
            return;
        }
        r destination = ((kotlin.j) C4423q.x0(listE1)).getDestination();
        if (!(destination instanceof InterfaceC1656d)) {
            parent = null;
            break;
        }
        Iterator it = C4423q.M0(listE1).iterator();
        while (true) {
            if (!it.hasNext()) {
                parent = null;
                break;
            }
            parent = ((kotlin.j) it.next()).getDestination();
            if (!(parent instanceof s) && !(parent instanceof InterfaceC1656d)) {
                break;
            }
        }
        HashMap map = new HashMap();
        for (kotlin.j jVar : C4423q.M0(listE1)) {
            AbstractC2335h.b maxLifecycle = jVar.getMaxLifecycle();
            r destination2 = jVar.getDestination();
            if (destination != null && destination2.getId() == destination.getId()) {
                AbstractC2335h.b bVar = AbstractC2335h.b.RESUMED;
                if (maxLifecycle != bVar) {
                    b bVar2 = this.navigatorState.get(get_navigatorProvider().d(jVar.getDestination().getNavigatorName()));
                    if (C4448t.a((bVar2 == null || (xVarC = bVar2.c()) == null || (value = xVarC.getValue()) == null) ? null : Boolean.valueOf(value.contains(jVar)), Boolean.TRUE) || ((atomicInteger = this.parentToChildCount.get(jVar)) != null && atomicInteger.get() == 0)) {
                        map.put(jVar, AbstractC2335h.b.STARTED);
                    } else {
                        map.put(jVar, bVar);
                    }
                }
                destination = destination.getParent();
            } else if (parent == null || destination2.getId() != parent.getId()) {
                jVar.l(AbstractC2335h.b.CREATED);
            } else {
                if (maxLifecycle == AbstractC2335h.b.RESUMED) {
                    jVar.l(AbstractC2335h.b.STARTED);
                } else {
                    AbstractC2335h.b bVar3 = AbstractC2335h.b.STARTED;
                    if (maxLifecycle != bVar3) {
                        map.put(jVar, bVar3);
                    }
                }
                parent = parent.getParent();
            }
        }
        for (kotlin.j jVar2 : listE1) {
            AbstractC2335h.b bVar4 = (AbstractC2335h.b) map.get(jVar2);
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
        C4448t.c(sVar);
        if (sVar.getId() == destinationId) {
            return this._graph;
        }
        kotlin.j jVarS = x().s();
        if (jVarS == null || (destination = jVarS.getDestination()) == null) {
            destination = this._graph;
            C4448t.c(destination);
        }
        return v(destination, destinationId);
    }

    public C4415i<kotlin.j> x() {
        return this.backQueue;
    }

    public kotlin.j y(int destinationId) {
        kotlin.j jVarPrevious;
        C4415i<kotlin.j> c4415iX = x();
        ListIterator<kotlin.j> listIterator = c4415iX.listIterator(c4415iX.size());
        do {
            if (!listIterator.hasPrevious()) {
                jVarPrevious = null;
                break;
            }
            jVarPrevious = listIterator.previous();
        } while (jVarPrevious.getDestination().getId() != destinationId);
        kotlin.j jVar = jVarPrevious;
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
