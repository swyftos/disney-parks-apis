package com.disney.wdpro.sag.data.copy;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.PeptasiaIconsKt;
import com.disney.wdpro.sag.confirmation.OrderConfirmationFragment;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProviderImpl;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoCopy;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000£\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0003\bé\u0002\b\u0007\u0018\u0000 õ\u00032\u00020\u0001:\u0002õ\u0003B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u0018J\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010\u0018J\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b \u0010\u0018J\u0017\u0010!\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b!\u0010\u0018J\u0019\u0010\"\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\"\u0010\u0018J\u0019\u0010#\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b#\u0010\u0018J\u0017\u0010$\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b$\u0010\u0018J\u0017\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010\u0012J\u0017\u0010'\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\fJ\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\u0012J\u0017\u0010*\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010\fJ\u0017\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010\u0012J\u001f\u00101\u001a\u00020\n2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u00020\n2\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\bH\u0016¢\u0006\u0004\b5\u00106J\u001f\u00107\u001a\u00020\n2\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\bH\u0016¢\u0006\u0004\b7\u00106J\u0019\u00108\u001a\u0004\u0018\u00010\n2\u0006\u00103\u001a\u00020\bH\u0016¢\u0006\u0004\b8\u0010\fJ\u0017\u00109\u001a\u00020\n2\u0006\u00103\u001a\u00020\bH\u0016¢\u0006\u0004\b9\u0010\fJ\u000f\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\n2\u0006\u00103\u001a\u00020\bH\u0016¢\u0006\u0004\b<\u0010\fJ\u0015\u0010>\u001a\b\u0012\u0004\u0012\u00020\n0=H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\n2\u0006\u00103\u001a\u00020\bH\u0016¢\u0006\u0004\b@\u0010\fJ\u0017\u0010B\u001a\u00020\n2\u0006\u0010A\u001a\u00020\nH\u0016¢\u0006\u0004\bB\u0010\u0012J\u0017\u0010C\u001a\u00020\n2\u0006\u00103\u001a\u00020\nH\u0016¢\u0006\u0004\bC\u0010\u0012J\u0017\u0010D\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\bD\u0010\fJ\u0017\u0010F\u001a\u00020\n2\u0006\u0010E\u001a\u00020\nH\u0016¢\u0006\u0004\bF\u0010\u0012J\u0017\u0010G\u001a\u00020\n2\u0006\u00103\u001a\u00020\bH\u0016¢\u0006\u0004\bG\u0010\fJ\u001f\u0010H\u001a\u00020\n2\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\bH\u0016¢\u0006\u0004\bH\u00106J\u0015\u0010I\u001a\b\u0012\u0004\u0012\u00020\n0=H\u0016¢\u0006\u0004\bI\u0010?J\u0019\u0010K\u001a\u00020\n2\b\u0010J\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bK\u0010\u0012J\u0017\u0010L\u001a\u00020\n2\u0006\u0010J\u001a\u00020\nH\u0016¢\u0006\u0004\bL\u0010\u0012J\u0017\u0010N\u001a\u00020\n2\u0006\u0010M\u001a\u00020\nH\u0016¢\u0006\u0004\bN\u0010\u0012J/\u0010R\u001a\u0004\u0018\u00010\n2\b\u0010O\u001a\u0004\u0018\u00010\n2\b\u0010P\u001a\u0004\u0018\u00010\n2\b\u0010Q\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bR\u0010SR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010TR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010UR\u001d\u0010[\u001a\u0004\u0018\u00010V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001d\u0010`\u001a\u0004\u0018\u00010\\8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010X\u001a\u0004\b^\u0010_R\u001d\u0010e\u001a\u0004\u0018\u00010a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010X\u001a\u0004\bc\u0010dR\u001d\u0010j\u001a\u0004\u0018\u00010f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bg\u0010X\u001a\u0004\bh\u0010iR\u001d\u0010o\u001a\u0004\u0018\u00010k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010X\u001a\u0004\bm\u0010nR\u001d\u0010t\u001a\u0004\u0018\u00010p8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010X\u001a\u0004\br\u0010sR!\u0010x\u001a\b\u0012\u0004\u0012\u00020u0=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010X\u001a\u0004\bw\u0010?R\u001d\u0010}\u001a\u0004\u0018\u00010y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bz\u0010X\u001a\u0004\b{\u0010|R \u0010\u0082\u0001\u001a\u0004\u0018\u00010~8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0004\b\u007f\u0010X\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\"\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0083\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0084\u0001\u0010X\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\"\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0088\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0089\u0001\u0010X\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\"\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008d\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008e\u0001\u0010X\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001e\u0010\u0092\u0001\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0005\b\u0094\u0001\u0010;R\u001e\u0010\u0095\u0001\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0095\u0001\u0010\u0093\u0001\u001a\u0005\b\u0096\u0001\u0010;R\u0016\u0010\u0098\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0097\u0001\u0010;R\u0016\u0010\u009a\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0099\u0001\u0010;R\u0016\u0010\u009c\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u009b\u0001\u0010;R\u0016\u0010\u009e\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u009d\u0001\u0010;R\u0016\u0010 \u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u0010;R\u0016\u0010¢\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¡\u0001\u0010;R\u0016\u0010¤\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b£\u0001\u0010;R\u0016\u0010¦\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010;R\u0016\u0010¨\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b§\u0001\u0010;R\u0016\u0010ª\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b©\u0001\u0010;R\u0016\u0010¬\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b«\u0001\u0010;R\u0016\u0010®\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u00ad\u0001\u0010;R\u0016\u0010°\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¯\u0001\u0010;R\u0016\u0010²\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b±\u0001\u0010;R\u0016\u0010´\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b³\u0001\u0010;R\u0016\u0010¶\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010;R\u0016\u0010¸\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b·\u0001\u0010;R\u0016\u0010º\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¹\u0001\u0010;R\u0016\u0010¼\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b»\u0001\u0010;R\u0016\u0010¾\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b½\u0001\u0010;R\u0016\u0010À\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¿\u0001\u0010;R\u0018\u0010Â\u0001\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÁ\u0001\u0010;R\u0016\u0010Ä\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÃ\u0001\u0010;R\u0016\u0010Æ\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÅ\u0001\u0010;R\u0016\u0010È\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÇ\u0001\u0010;R\u0016\u0010Ê\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÉ\u0001\u0010;R\u0016\u0010Ì\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bË\u0001\u0010;R\u0016\u0010Î\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÍ\u0001\u0010;R\u0016\u0010Ð\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÏ\u0001\u0010;R\u0016\u0010Ò\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÑ\u0001\u0010;R\u0016\u0010Ô\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÓ\u0001\u0010;R\u0016\u0010Ö\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÕ\u0001\u0010;R\u0016\u0010Ø\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b×\u0001\u0010;R\u0016\u0010Ú\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÙ\u0001\u0010;R\u0016\u0010Ü\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÛ\u0001\u0010;R\u0016\u0010Þ\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÝ\u0001\u0010;R\u0016\u0010à\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bß\u0001\u0010;R\u0016\u0010â\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bá\u0001\u0010;R\u0016\u0010ä\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bã\u0001\u0010;R\u0016\u0010æ\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bå\u0001\u0010;R\u0016\u0010è\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bç\u0001\u0010;R\u0016\u0010ê\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bé\u0001\u0010;R\u0016\u0010ì\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bë\u0001\u0010;R\u0016\u0010î\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bí\u0001\u0010;R\u0016\u0010ð\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bï\u0001\u0010;R\u0016\u0010ò\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bñ\u0001\u0010;R\u0016\u0010ô\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bó\u0001\u0010;R\u0016\u0010ö\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bõ\u0001\u0010;R\u0016\u0010ø\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b÷\u0001\u0010;R\u0016\u0010ú\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bù\u0001\u0010;R\u0016\u0010ü\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bû\u0001\u0010;R\u0016\u0010þ\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bý\u0001\u0010;R\u0016\u0010\u0080\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÿ\u0001\u0010;R\u0016\u0010\u0082\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0002\u0010;R\u0016\u0010\u0084\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0002\u0010;R\u0016\u0010\u0086\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0002\u0010;R\u0016\u0010\u0088\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0002\u0010;R\u0016\u0010\u008a\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0002\u0010;R\u0016\u0010\u008c\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0002\u0010;R\u0016\u0010\u008e\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008d\u0002\u0010;R\u0016\u0010\u0090\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008f\u0002\u0010;R\u0016\u0010\u0092\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0091\u0002\u0010;R\u0016\u0010\u0094\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0002\u0010;R\u0016\u0010\u0096\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0095\u0002\u0010;R\u0016\u0010\u0098\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0097\u0002\u0010;R\u0016\u0010\u009a\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0099\u0002\u0010;R\u0016\u0010\u009c\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009b\u0002\u0010;R\u0016\u0010\u009e\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009d\u0002\u0010;R\u0016\u0010 \u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0002\u0010;R\u0016\u0010¢\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¡\u0002\u0010;R\u0016\u0010¤\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b£\u0002\u0010;R\u0016\u0010¦\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¥\u0002\u0010;R\u0016\u0010¨\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b§\u0002\u0010;R\u0016\u0010ª\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b©\u0002\u0010;R\u0016\u0010¬\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b«\u0002\u0010;R\u0016\u0010®\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u00ad\u0002\u0010;R\u0016\u0010°\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¯\u0002\u0010;R\u0016\u0010²\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b±\u0002\u0010;R\u0016\u0010´\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b³\u0002\u0010;R\u0016\u0010¶\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bµ\u0002\u0010;R\u0016\u0010¸\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b·\u0002\u0010;R\u0016\u0010º\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¹\u0002\u0010;R\u0016\u0010¼\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b»\u0002\u0010;R\u0016\u0010¾\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b½\u0002\u0010;R\u0016\u0010À\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¿\u0002\u0010;R\u0016\u0010Â\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÁ\u0002\u0010;R\u0016\u0010Ä\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÃ\u0002\u0010;R\u0016\u0010Æ\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÅ\u0002\u0010;R\u0016\u0010È\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÇ\u0002\u0010;R\u0016\u0010Ê\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÉ\u0002\u0010;R\u0016\u0010Ì\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bË\u0002\u0010;R\u0016\u0010Î\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÍ\u0002\u0010;R\u0016\u0010Ð\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÏ\u0002\u0010;R\u0016\u0010Ò\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÑ\u0002\u0010;R\u0016\u0010Ô\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÓ\u0002\u0010;R\u0016\u0010Ö\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÕ\u0002\u0010;R\u0016\u0010Ø\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b×\u0002\u0010;R\u0016\u0010Ú\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÙ\u0002\u0010;R\u0016\u0010Ü\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÛ\u0002\u0010;R\u0016\u0010Þ\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÝ\u0002\u0010;R\u0016\u0010à\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bß\u0002\u0010;R\u0016\u0010â\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bá\u0002\u0010;R\u0016\u0010ä\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bã\u0002\u0010;R\u0016\u0010æ\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bå\u0002\u0010;R\u0016\u0010è\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bç\u0002\u0010;R\u0016\u0010ê\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bé\u0002\u0010;R\u0016\u0010ì\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bë\u0002\u0010;R\u0016\u0010î\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bí\u0002\u0010;R\u0016\u0010ð\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bï\u0002\u0010;R\u0016\u0010ò\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bñ\u0002\u0010;R\u0016\u0010ô\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bó\u0002\u0010;R\u0016\u0010ö\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bõ\u0002\u0010;R\u0016\u0010ø\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b÷\u0002\u0010;R\u0016\u0010ú\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bù\u0002\u0010;R\u0016\u0010ü\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bû\u0002\u0010;R\u0016\u0010þ\u0002\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bý\u0002\u0010;R\u0016\u0010\u0080\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÿ\u0002\u0010;R\u0016\u0010\u0082\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0003\u0010;R\u0016\u0010\u0084\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0003\u0010;R\u0016\u0010\u0086\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0003\u0010;R\u0016\u0010\u0088\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0003\u0010;R\u0016\u0010\u008a\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0003\u0010;R\u0016\u0010\u008c\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0003\u0010;R\u0016\u0010\u008e\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008d\u0003\u0010;R\u0016\u0010\u0090\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008f\u0003\u0010;R\u0016\u0010\u0092\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0091\u0003\u0010;R\u0016\u0010\u0094\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0003\u0010;R\u0016\u0010\u0096\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0095\u0003\u0010;R\u0016\u0010\u0098\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0097\u0003\u0010;R\u0016\u0010\u009a\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0099\u0003\u0010;R\u0016\u0010\u009c\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009b\u0003\u0010;R\u0016\u0010\u009e\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009d\u0003\u0010;R\u0016\u0010 \u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0003\u0010;R\u0018\u0010¢\u0003\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¡\u0003\u0010;R\u0016\u0010¤\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b£\u0003\u0010;R\u0016\u0010¦\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¥\u0003\u0010;R\u0016\u0010¨\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b§\u0003\u0010;R\u0016\u0010ª\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b©\u0003\u0010;R\u0016\u0010¬\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b«\u0003\u0010;R\u0016\u0010®\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u00ad\u0003\u0010;R\u0016\u0010°\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¯\u0003\u0010;R\u0016\u0010²\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b±\u0003\u0010;R\u0016\u0010´\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b³\u0003\u0010;R\u0016\u0010¶\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bµ\u0003\u0010;R\u0016\u0010¸\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b·\u0003\u0010;R\u0016\u0010º\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¹\u0003\u0010;R\u0016\u0010¼\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b»\u0003\u0010;R\u0016\u0010¾\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b½\u0003\u0010;R\u0016\u0010À\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¿\u0003\u0010;R\u0016\u0010Â\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÁ\u0003\u0010;R\u0016\u0010Ä\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÃ\u0003\u0010;R\u0016\u0010Æ\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÅ\u0003\u0010;R\u0016\u0010È\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÇ\u0003\u0010;R\u0016\u0010Ê\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÉ\u0003\u0010;R\u0016\u0010Ì\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bË\u0003\u0010;R\u0016\u0010Î\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÍ\u0003\u0010;R\u0016\u0010Ð\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÏ\u0003\u0010;R\u0016\u0010Ò\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÑ\u0003\u0010;R\u0016\u0010Ô\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÓ\u0003\u0010;R\u0016\u0010Ö\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÕ\u0003\u0010;R\u0016\u0010Ø\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b×\u0003\u0010;R\u0016\u0010Ú\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÙ\u0003\u0010;R\u0016\u0010Ü\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÛ\u0003\u0010;R\u0016\u0010Þ\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÝ\u0003\u0010;R\u0016\u0010à\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bß\u0003\u0010;R\u0016\u0010â\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bá\u0003\u0010;R\u0016\u0010ä\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bã\u0003\u0010;R\u0016\u0010æ\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bå\u0003\u0010;R\u0016\u0010è\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bç\u0003\u0010;R\u0016\u0010ê\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bé\u0003\u0010;R\u0016\u0010ì\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bë\u0003\u0010;R\u0016\u0010î\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bí\u0003\u0010;R\u0016\u0010ð\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bï\u0003\u0010;R\u0016\u0010ò\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bñ\u0003\u0010;R\u0016\u0010ô\u0003\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bó\u0003\u0010;¨\u0006ö\u0003"}, d2 = {"Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProviderImpl;", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;", "repository", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;)V", "", "resId", "", "getString", "(I)Ljava/lang/String;", "quantity", "bagMaxQuantityReachedMessage", "bagCellQuantity", "productName", "getAccessibilityForRemoveItemButton", "(Ljava/lang/String;)Ljava/lang/String;", "numberOfItems", "getAccessibilityBubbleBag", "", "isPriceChecker", "loadingProductDetails", "(Z)Ljava/lang/String;", "titleScanner", "typeBarcodeManually", "titleManualEnterCode", "textManualEnterCode", "placeholderManualEnterCode", "barcodeLengthManualEnterCode", "scanBarcodeManualEnterCode", "submitCTAManualEnterCode", "getProductToastCta", "getProductToastMMCIcon", "getProductToastMMCDescription", "getProductToastDisclaimerText", "env", "priceCheckerDialogCameraSettingsMessage", "checkoutConfirmationPaymentItemCount", "typePayment", "checkoutErrorPayment", "confirmationPaymentItemCount", "endingNumber", "confirmationPaymentCardFormat", "", OrderConfirmationFragment.PURCHASE_DATE, "Lcom/disney/wdpro/commons/x;", "time", "confirmationPaymentPlacedOn", "(JLcom/disney/wdpro/commons/x;)Ljava/lang/String;", "step", "totalSteps", "getTutorialPrimaryCta", "(II)Ljava/lang/String;", "getTutorialPrimaryCtaAccessibility", "getTutorialStepMessage", "getTutorialDismissButtonText", "getTutorialCloseButtonText", "()Ljava/lang/String;", "tutorialStepText", "", "tutorialMessages", "()Ljava/util/List;", "tutorialAnalyticsStep", "nextButtonText", "tutorialAnalyticsLinkType", "tutorialAnalyticsPageDetailName", "tutorialAssetId", "copy", "tutorialDismissDescription", "tutorialLottieAnimationDescription", "tutorialStepDescription", "tutorialMessagesAccessibility", "storeName", "checkoutTooFarLocationSubHeader", "locationValidatorLocationServicesNotInRangeDetail", "type", "getStoreListUpLiftStoreCardOperatingHourLabel", "label", "start", "end", "storeListUpLiftStoreCardOperatingHourLine", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy;", "bagCopy$delegate", "Lkotlin/Lazy;", "getBagCopy", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$BagScreenCopy;", "bagCopy", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$OrderSummaryScreenCopy;", "orderSummaryCopy$delegate", "getOrderSummaryCopy", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$OrderSummaryScreenCopy;", "orderSummaryCopy", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ConfirmationScreenCopy;", "confirmationCopy$delegate", "getConfirmationCopy", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ConfirmationScreenCopy;", "confirmationCopy", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$AddItemScreensCopy;", "addItemToBagCopy$delegate", "getAddItemToBagCopy", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$AddItemScreensCopy;", "addItemToBagCopy", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy;", "priceCheckerCopy$delegate", "getPriceCheckerCopy", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PriceCheckerScreensCopy;", "priceCheckerCopy", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ScannerErrors;", "scannerErrors$delegate", "getScannerErrors", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$ScannerErrors;", "scannerErrors", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$TutorialSteps;", "tutorialSteps$delegate", "getTutorialSteps", "tutorialSteps", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PurchaseHistory;", "purchaseHistory$delegate", "getPurchaseHistory", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$PurchaseHistory;", "purchaseHistory", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreSelection;", "storeSelection$delegate", "getStoreSelection", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreSelection;", "storeSelection", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$LocationValidatorCopy;", "locationValidatorCopy$delegate", "getLocationValidatorCopy", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$LocationValidatorCopy;", "locationValidatorCopy", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftCopy;", "storeListUpLiftCopy$delegate", "getStoreListUpLiftCopy", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$StoreListUpLiftCopy;", "storeListUpLiftCopy", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$CheckoutScreenCopy;", "checkoutCopy$delegate", "getCheckoutCopy", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy$CheckoutScreenCopy;", "checkoutCopy", "checkoutVisaNoSelectedDiscountRemainder", "Ljava/lang/String;", "getCheckoutVisaNoSelectedDiscountRemainder", "checkoutVisaUnSelectedDiscountRemovalReminder", "getCheckoutVisaUnSelectedDiscountRemovalReminder", "getToastAddItemCta", "toastAddItemCta", "getToastAddItemDisclaimerText", "toastAddItemDisclaimerText", "getPriceCheckerDialogMMCDescription", "priceCheckerDialogMMCDescription", "getPriceCheckerDialogMMCIcon", "priceCheckerDialogMMCIcon", "getPriceCheckerDialogMMCCTA", "priceCheckerDialogMMCCTA", "getPriceCheckerDialogMMCDisclaimer", "priceCheckerDialogMMCDisclaimer", "getTitleSectionStoresNearMe", "titleSectionStoresNearMe", "getStoreListScreenHeader", "storeListScreenHeader", "getStoreListPurchaseHistoryCta", "storeListPurchaseHistoryCta", "getBagDialogConfirmationRemoveItemDismissIcon", "bagDialogConfirmationRemoveItemDismissIcon", "getBagDialogConfirmationRemoveItemTitle", "bagDialogConfirmationRemoveItemTitle", "getBagDialogConfirmationRemoveItemCancel", "bagDialogConfirmationRemoveItemCancel", "getBagDialogConfirmationRemoveItemRemove", "bagDialogConfirmationRemoveItemRemove", "getBagCellDeleteCTA", "bagCellDeleteCTA", "getBagCellSwipeToDeleteCTA", "bagCellSwipeToDeleteCTA", "getBagCheckout", "bagCheckout", "getBagDiscountsWillBeShownAtCheckout", "bagDiscountsWillBeShownAtCheckout", "getBagEmptyTitle", "bagEmptyTitle", "getBagEmptyDescription", "bagEmptyDescription", "getBagEmptyViewTutorial", "bagEmptyViewTutorial", "getBagEmptyScanCTA", "bagEmptyScanCTA", "getBagFeesDisclaimer", "bagFeesDisclaimer", "getBagLeaveDialogTitle", "bagLeaveDialogTitle", "getBagLeaveDialogMessage", "bagLeaveDialogMessage", "getBagLeaveDialogConfirmCTA", "bagLeaveDialogConfirmCTA", "getBagLeaveDialogDenyCTA", "bagLeaveDialogDenyCTA", "getBagLoadersAddItem", "bagLoadersAddItem", "getBagLoadersCalculate", "bagLoadersCalculate", "getBagNavBarTitle", "bagNavBarTitle", "getBagRestoreDialogTitle", "bagRestoreDialogTitle", "getBagRestoreDialogMessage", "bagRestoreDialogMessage", "getBagRestoreDialogConfirmCTA", "bagRestoreDialogConfirmCTA", "getBagRestoreDialogDenyCTA", "bagRestoreDialogDenyCTA", "getBagScanCTA", "bagScanCTA", "getBagSubtotal", "bagSubtotal", "getBagWhereIsMyDiscount", "bagWhereIsMyDiscount", "getBagErrorsTitle", "bagErrorsTitle", "getBagErrorsMessage", "bagErrorsMessage", "getBagErrorsLocationNotAvailable", "bagErrorsLocationNotAvailable", "getBagErrorsFindAnotherStoreCta", "bagErrorsFindAnotherStoreCta", "getBagErrorsPrivacyErrorTitle", "bagErrorsPrivacyErrorTitle", "getBagErrorsPrivacyErrorMessage", "bagErrorsPrivacyErrorMessage", "getBagErrorsLocationPermissionDenied", "bagErrorsLocationPermissionDenied", "getDialogConfirmationRemoveAccessibilityDismissButton", "dialogConfirmationRemoveAccessibilityDismissButton", "getBubbleBagIcon", "bubbleBagIcon", "getAccessibilityBubbleBagIconRole", "accessibilityBubbleBagIconRole", "getAddingToBag", "addingToBag", "getMaxQuantityError", "maxQuantityError", "getAlcoholTobaccoError", "alcoholTobaccoError", "getAddItemErrorsTitle", "addItemErrorsTitle", "getAddItemBarcodeNotFound", "addItemBarcodeNotFound", "getAddItemConnectivityError", "addItemConnectivityError", "getFlashLightTitleError", "flashLightTitleError", "getFlashLightDetailError", "flashLightDetailError", "getScannerCameraTitleError", "scannerCameraTitleError", "getScannerCameraDetailError", "scannerCameraDetailError", "getManualEntryInvalidBarcodeText", "manualEntryInvalidBarcodeText", "getToastAddItemCtaItemAdded", "toastAddItemCtaItemAdded", "getToastAddItemIconItemAdded", "toastAddItemIconItemAdded", "getPriceCheckerFeatureDisabledScreenHeader", "priceCheckerFeatureDisabledScreenHeader", "getPriceCheckerFeatureDisabledScreenTitle", "priceCheckerFeatureDisabledScreenTitle", "getPriceCheckerFeatureDisabledScreenCopy", "priceCheckerFeatureDisabledScreenCopy", "getPriceCheckerFeatureDisabledScreenCta", "priceCheckerFeatureDisabledScreenCta", "getPriceCheckerDialogCameraSettingsTitle", "priceCheckerDialogCameraSettingsTitle", "getPriceCheckerDialogCameraSettingsDismissCTA", "priceCheckerDialogCameraSettingsDismissCTA", "getPriceCheckerDialogCameraSettingsSettingsCTA", "priceCheckerDialogCameraSettingsSettingsCTA", "getPriceCheckerErrorGettingSettings", "priceCheckerErrorGettingSettings", "getPriceCheckerErrorGettingPriceTitle", "priceCheckerErrorGettingPriceTitle", "getPriceCheckerErrorGettingPriceMessage", "priceCheckerErrorGettingPriceMessage", "getPriceCheckerErrorConnectivity", "priceCheckerErrorConnectivity", "getPriceCheckerDialogMMCCloseIcon", "priceCheckerDialogMMCCloseIcon", "getPriceCheckerDialogMMCCTAItemAdded", "priceCheckerDialogMMCCTAItemAdded", "getCheckoutGetTermsAndConditions", "checkoutGetTermsAndConditions", "getCheckoutGetTermsAndConditionsTitleTermsOfUse", "checkoutGetTermsAndConditionsTitleTermsOfUse", "getCheckoutDiscountTitle", "checkoutDiscountTitle", "getCheckoutFeesSectionTitle", "checkoutFeesSectionTitle", "getCheckoutPurchaseButton", "checkoutPurchaseButton", "getCheckoutPaymentHeaderTitle", "checkoutPaymentHeaderTitle", "getCheckoutOfficialCardTitle", "checkoutOfficialCardTitle", "getCheckoutTitleScreen", "checkoutTitleScreen", "getCheckoutItemOriginalPrice", "checkoutItemOriginalPrice", "getCheckoutItemTotalTitle", "checkoutItemTotalTitle", "getCheckoutItemTotalDiscount", "checkoutItemTotalDiscount", "getCheckoutItemTaxes", "checkoutItemTaxes", "getCheckoutItemSubTotal", "checkoutItemSubTotal", "getCheckoutItemPrices", "checkoutItemPrices", "getCheckoutPaymentErrorCreditCard", "checkoutPaymentErrorCreditCard", "getCheckoutPaymentErrorDebitCard", "checkoutPaymentErrorDebitCard", "getCheckoutPaymentErrorDisneyGiftCard", "checkoutPaymentErrorDisneyGiftCard", "getCheckoutPaymentErrorDisneyRewardRedemptionCard", "checkoutPaymentErrorDisneyRewardRedemptionCard", "getCheckoutPaymentErrorDisneyVisaCard", "checkoutPaymentErrorDisneyVisaCard", "getCheckoutPaymentTitle", "checkoutPaymentTitle", "getCheckoutErrorOrderError", "checkoutErrorOrderError", "getCheckoutErrorTitle", "checkoutErrorTitle", "getCheckoutErrorMessage", "checkoutErrorMessage", "getCheckoutErrorSecondaryButton", "checkoutErrorSecondaryButton", "getCheckoutErrorDescription", "checkoutErrorDescription", "getCheckoutRetryButton", "checkoutRetryButton", "getCheckoutErrorSessionExpired", "checkoutErrorSessionExpired", "getCheckoutErrorTryAgain", "checkoutErrorTryAgain", "getConfirmationHeaderDisclaimer", "confirmationHeaderDisclaimer", "getConfirmationImDoneButton", "confirmationImDoneButton", "getConfirmationHeaderTitle", "confirmationHeaderTitle", "getConfirmationExistingPurchaseHeaderTitle", "confirmationExistingPurchaseHeaderTitle", "getConfirmationHeaderThankYou", "confirmationHeaderThankYou", "getConfirmationHeaderShowCode", "confirmationHeaderShowCode", "getConfirmationCurrentTimeDescription", "confirmationCurrentTimeDescription", "getConfirmationPurchasedDescription", "confirmationPurchasedDescription", "getConfirmationOrderIdDescription", "confirmationOrderIdDescription", "getConfirmationTotalItemsDescription", "confirmationTotalItemsDescription", "getConfirmationTotalPriceDescription", "confirmationTotalPriceDescription", "getConfirmationPaymentTitle", "confirmationPaymentTitle", "getConfirmationPaymentOriginalPrice", "confirmationPaymentOriginalPrice", "getConfirmationPaymentTotalDiscount", "confirmationPaymentTotalDiscount", "getConfirmationPaymentSubTotal", "confirmationPaymentSubTotal", "getConfirmationPaymentTax", "confirmationPaymentTax", "getConfirmationPaymentTotalPaymentDue", "confirmationPaymentTotalPaymentDue", "getConfirmationPaymentPrices", "confirmationPaymentPrices", "getConfirmationPaymentGift", "confirmationPaymentGift", "getConfirmationPaymentReward", "confirmationPaymentReward", "getConfirmationErrorBannerTitle", "confirmationErrorBannerTitle", "getConfirmationErrorBannerMessage", "confirmationErrorBannerMessage", "getCheckoutPreciseLocationTitle", "checkoutPreciseLocationTitle", "getCheckoutPreciseLocationHeader", "checkoutPreciseLocationHeader", "getCheckoutPreciseLocationSubHeader", "checkoutPreciseLocationSubHeader", "getCheckoutPreciseLocationButton", "checkoutPreciseLocationButton", "getCheckoutTooFarLocationHeader", "checkoutTooFarLocationHeader", "getCheckoutTooFarLocationButton", "checkoutTooFarLocationButton", "getCheckoutLocationServicesRequiredTitle", "checkoutLocationServicesRequiredTitle", "getCheckoutLocationServicesRequiredHeader", "checkoutLocationServicesRequiredHeader", "getCheckoutLocationServicesRequiredSubHeader", "checkoutLocationServicesRequiredSubHeader", "getCheckoutLocationServicesRequiredButton", "checkoutLocationServicesRequiredButton", "getPurchaseHistoryHeader", "purchaseHistoryHeader", "getPurchaseHistoryFooterMessage", "purchaseHistoryFooterMessage", "getPurchaseHistoryViewDetailsCta", "purchaseHistoryViewDetailsCta", "getPurchaseHistoryEmptyTitle", "purchaseHistoryEmptyTitle", "getPurchaseHistoryEmptyMessage", "purchaseHistoryEmptyMessage", "getLocationValidatorLocationServiceOffNavTitle", "locationValidatorLocationServiceOffNavTitle", "getLocationValidatorLocationServiceOffTitle", "locationValidatorLocationServiceOffTitle", "getLocationValidatorLocationServiceOffDetail", "locationValidatorLocationServiceOffDetail", "getLocationValidatorLocationServiceOffCta", "locationValidatorLocationServiceOffCta", "getLocationValidatorLocationServiceOffSettingsCta", "locationValidatorLocationServiceOffSettingsCta", "getLocationValidatorLocationServiceOffCancelCta", "locationValidatorLocationServiceOffCancelCta", "getLocationValidatorPreciseLocationOffNavTitle", "locationValidatorPreciseLocationOffNavTitle", "getLocationValidatorPreciseLocationOffTitle", "locationValidatorPreciseLocationOffTitle", "getLocationValidatorPreciseLocationOffDetail", "locationValidatorPreciseLocationOffDetail", "getLocationValidatorPreciseLocationOffCta", "locationValidatorPreciseLocationOffCta", "getLocationValidatorLocationServicesNotInRangeTitle", "locationValidatorLocationServicesNotInRangeTitle", "getLocationValidatorLocationServicesNotInRangeDefaultStore", "locationValidatorLocationServicesNotInRangeDefaultStore", "getLocationValidatorLocationServicesNotInRangeCta", "locationValidatorLocationServicesNotInRangeCta", "getStoreListUpLiftTitle", "storeListUpLiftTitle", "getStoreListUpLiftStoreCardStartScanningCTA", "storeListUpLiftStoreCardStartScanningCTA", "getStoreListUpLiftParticipantStoresTitle", "storeListUpLiftParticipantStoresTitle", "getStoreListUpLiftOtherParticipantStoresTitle", "storeListUpLiftOtherParticipantStoresTitle", "getStoreListUpLiftParticipantStoresDescription", "storeListUpLiftParticipantStoresDescription", "getStoreListUpLiftNeedHelpPurchaseHistoryLabel", "storeListUpLiftNeedHelpPurchaseHistoryLabel", "getStoreListUpLiftNeedHelpPurchaseHistoryIcon", "storeListUpLiftNeedHelpPurchaseHistoryIcon", "getStoreListUpLiftNeedHelpTutorialLabel", "storeListUpLiftNeedHelpTutorialLabel", "getStoreListUpLiftNeedHelpTutorialIcon", "storeListUpLiftNeedHelpTutorialIcon", "getStoreListUpLiftNeedHelpLearnMoreLabel", "storeListUpLiftNeedHelpLearnMoreLabel", "getStoreListUpLiftNeedHelpLearnMoreIcon", "storeListUpLiftNeedHelpLearnMoreIcon", "getStoreListUpLiftNeedHelpTitle", "storeListUpLiftNeedHelpTitle", "getStoreListUpLiftErrorTitle", "storeListUpLiftErrorTitle", "getStoreListUpLiftErrorMessage", "storeListUpLiftErrorMessage", "getStoreListUpLiftErrorCta", "storeListUpLiftErrorCta", "getStoreListUpLiftCloseIcon", "storeListUpLiftCloseIcon", "getStoreListUpLiftYouAreHereLabel", "storeListUpLiftYouAreHereLabel", "getStoreListUpLiftExpandLocationsTitle", "storeListUpLiftExpandLocationsTitle", "getStoreListUpLiftExpandLocationsIcon", "storeListUpLiftExpandLocationsIcon", "getStoreListUpLiftCollapseLocationsTitle", "storeListUpLiftCollapseLocationsTitle", "getStoreListUpLiftCollapseLocationsIcon", "storeListUpLiftCollapseLocationsIcon", "getStoreListUpLiftSavedItemsDialogTitle", "storeListUpLiftSavedItemsDialogTitle", "getStoreListUpLiftSavedItemsDialogMessage", "storeListUpLiftSavedItemsDialogMessage", "getStoreListUpLiftSavedItemsDialogNoCTA", "storeListUpLiftSavedItemsDialogNoCTA", "getStoreListUpLiftSavedItemsDialogYesCTA", "storeListUpLiftSavedItemsDialogYesCTA", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanAndGoCopyProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAndGoCopyProviderImpl.kt\ncom/disney/wdpro/sag/data/copy/ScanAndGoCopyProviderImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1192:1\n1#2:1193\n*E\n"})
public final class ScanAndGoCopyProviderImpl implements ScanAndGoCopyProvider {

    @NotNull
    private static final String REPLACE_CARD_PAYMENT_COPY = "<card>";

    @NotNull
    private static final String REPLACE_ENDING_NUMBER_COPY = "<number>";

    @NotNull
    private static final String REPLACE_END_TIME_COPY = "<endTime>";

    @NotNull
    private static final String REPLACE_MAX_QUANTITY_COPY = "<maxQuantity>";

    @NotNull
    private static final String REPLACE_PAYMENT_ITEM_COUNT = "%d";

    @NotNull
    private static final String REPLACE_PLACED_ON_DATE_COPY = "<date>";

    @NotNull
    private static final String REPLACE_START_TIME_COPY = "<startTime>";

    @NotNull
    private static final String REPLACE_STORE_NAME_COPY = "<name>";

    @NotNull
    private static final String REPLACE_TYPE_COPY = "<type>";

    /* JADX INFO: renamed from: addItemToBagCopy$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy addItemToBagCopy;

    /* JADX INFO: renamed from: bagCopy$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bagCopy;

    /* JADX INFO: renamed from: checkoutCopy$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy checkoutCopy;

    @NotNull
    private final String checkoutVisaNoSelectedDiscountRemainder;

    @NotNull
    private final String checkoutVisaUnSelectedDiscountRemovalReminder;

    /* JADX INFO: renamed from: confirmationCopy$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy confirmationCopy;

    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: locationValidatorCopy$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy locationValidatorCopy;

    /* JADX INFO: renamed from: orderSummaryCopy$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy orderSummaryCopy;

    /* JADX INFO: renamed from: priceCheckerCopy$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy priceCheckerCopy;

    /* JADX INFO: renamed from: purchaseHistory$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy purchaseHistory;

    @NotNull
    private final ScanAndGoRepository repository;

    /* JADX INFO: renamed from: scannerErrors$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy scannerErrors;

    /* JADX INFO: renamed from: storeListUpLiftCopy$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy storeListUpLiftCopy;

    /* JADX INFO: renamed from: storeSelection$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy storeSelection;

    /* JADX INFO: renamed from: tutorialSteps$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tutorialSteps;
    public static final int $stable = 8;

    @NotNull
    private static final Regex CONTAINS_INTEGER_REGEX = new Regex("\\d+");

    @Inject
    public ScanAndGoCopyProviderImpl(@NotNull Context context, @NotNull ScanAndGoRepository scanAndGoRepository) {
        ScanAndGoCopy.DisneyVisaDisclaimer disneyVisaDisclaimers;
        String checkoutVisaUnSelectedDiscountRemovalReminder;
        ScanAndGoCopy.DisneyVisaDisclaimer disneyVisaDisclaimers2;
        String checkoutVisaNoSelectedDiscountReminder;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scanAndGoRepository, "repository");
        this.context = context;
        this.repository = scanAndGoRepository;
        this.bagCopy = LazyKt.lazy(new Function0() { // from class: k60.u4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.bagCopy_delegate$lambda$0(this.a);
            }
        });
        this.orderSummaryCopy = LazyKt.lazy(new Function0() { // from class: k60.y4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.orderSummaryCopy_delegate$lambda$0(this.a);
            }
        });
        this.confirmationCopy = LazyKt.lazy(new Function0() { // from class: k60.z4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.confirmationCopy_delegate$lambda$0(this.a);
            }
        });
        this.addItemToBagCopy = LazyKt.lazy(new Function0() { // from class: k60.a5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.addItemToBagCopy_delegate$lambda$0(this.a);
            }
        });
        this.priceCheckerCopy = LazyKt.lazy(new Function0() { // from class: k60.b5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.priceCheckerCopy_delegate$lambda$0(this.a);
            }
        });
        this.scannerErrors = LazyKt.lazy(new Function0() { // from class: k60.c5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.scannerErrors_delegate$lambda$0(this.a);
            }
        });
        this.tutorialSteps = LazyKt.lazy(new Function0() { // from class: k60.d5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.tutorialSteps_delegate$lambda$0(this.a);
            }
        });
        this.purchaseHistory = LazyKt.lazy(new Function0() { // from class: k60.e5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.purchaseHistory_delegate$lambda$0(this.a);
            }
        });
        this.storeSelection = LazyKt.lazy(new Function0() { // from class: k60.f5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.storeSelection_delegate$lambda$0(this.a);
            }
        });
        this.locationValidatorCopy = LazyKt.lazy(new Function0() { // from class: k60.g5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.locationValidatorCopy_delegate$lambda$0(this.a);
            }
        });
        this.storeListUpLiftCopy = LazyKt.lazy(new Function0() { // from class: k60.v4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.storeListUpLiftCopy_delegate$lambda$0(this.a);
            }
        });
        this.checkoutCopy = LazyKt.lazy(new Function0() { // from class: k60.w4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.checkoutCopy_delegate$lambda$0(this.a);
            }
        });
        ScanAndGoCopy.OrderSummaryScreenCopy orderSummaryCopy = getOrderSummaryCopy();
        this.checkoutVisaNoSelectedDiscountRemainder = (orderSummaryCopy == null || (disneyVisaDisclaimers2 = orderSummaryCopy.getDisneyVisaDisclaimers()) == null || (checkoutVisaNoSelectedDiscountReminder = disneyVisaDisclaimers2.getCheckoutVisaNoSelectedDiscountReminder()) == null) ? getString(R.string.checkoutVisaNoSelectedDiscountRemainder) : checkoutVisaNoSelectedDiscountReminder;
        ScanAndGoCopy.OrderSummaryScreenCopy orderSummaryCopy2 = getOrderSummaryCopy();
        this.checkoutVisaUnSelectedDiscountRemovalReminder = (orderSummaryCopy2 == null || (disneyVisaDisclaimers = orderSummaryCopy2.getDisneyVisaDisclaimers()) == null || (checkoutVisaUnSelectedDiscountRemovalReminder = disneyVisaDisclaimers.getCheckoutVisaUnSelectedDiscountRemovalReminder()) == null) ? getString(R.string.checkoutVisaUnSelectedDiscountRemovalReminder) : checkoutVisaUnSelectedDiscountRemovalReminder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_addItemBarcodeNotFound_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_barcode_not_found);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_addItemConnectivityError_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scango_barcode_manual_scan_connectivity_issue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_addItemErrorsTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_something_went_wrong_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_addingToBag_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.loader_getting_item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_alcoholTobaccoError_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_product_not_purchasable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagCellDeleteCTA_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_bag_item_dialog_confirmation_remove);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagCellSwipeToDeleteCTA_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_bag_item_dialog_confirmation_remove);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagCheckout_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_my_bag_checkout_btn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagDialogConfirmationRemoveItemCancel_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_bag_item_dialog_confirmation_cancel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagDialogConfirmationRemoveItemRemove_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_bag_item_dialog_confirmation_remove);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagDialogConfirmationRemoveItemTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_bag_item_dialog_confirmation_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagDiscountsWillBeShownAtCheckout_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_my_bag_discount_notice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagEmptyDescription_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_my_bag_start_scanning_items_text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagEmptyScanCTA_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_bag_empty_state_button_scan);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagEmptyTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_my_bag_your_bag_is_empty_text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagEmptyViewTutorial_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_my_bag_view_tutorial);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagErrorsFindAnotherStoreCta_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_unavailable_button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagErrorsLocationNotAvailable_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_my_bag_store_unavailable_text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagErrorsLocationPermissionDenied_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_permission_denied_location_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagErrorsMessage_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_please_try_again);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagErrorsPrivacyErrorMessage_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.permissions_privacy_error_text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagErrorsPrivacyErrorTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.permissions_privacy_error_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagErrorsTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_something_went_wrong_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagLeaveDialogConfirmCTA_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_my_bag_warning_dialog_leave);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagLeaveDialogDenyCTA_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_my_bag_warning_dialog_cancel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagLeaveDialogMessage_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_my_bag_warning_dialog_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagLeaveDialogTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.empty_string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagLoadersAddItem_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.loader_getting_item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagLoadersCalculate_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.retrieving_checkout_details);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagNavBarTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_orders_screen_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagRestoreDialogConfirmCTA_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_button_keep_bag);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagRestoreDialogDenyCTA_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_button_no_thanks);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagRestoreDialogMessage_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_want_to_keep_this_shopping_bag_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagRestoreDialogTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_want_to_keep_this_shopping_bag_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagScanCTA_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_my_bag_scan_btn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagSubtotal_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_subtotal_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_bagWhereIsMyDiscount_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.checkout_where_is_my_discount_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutDiscountTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.checkout_where_is_my_discount_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutErrorDescription_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_there_was_a_problem_loading_requested);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutErrorMessage_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_checkout_error_message_session_expired);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutErrorOrderError_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_banner_your_purchase_has_not_gone_through);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutErrorSecondaryButton_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_checkout_error_button_session_expired);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutErrorSessionExpired_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_checkout_error_title_session_expired);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutErrorTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_something_went_wrong);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutErrorTryAgain_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_please_try_again);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutFeesSectionTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_fees_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutGetTermsAndConditionsTitleTermsOfUse_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.title_terms_of_use);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutGetTermsAndConditions_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.checkout_agree_terms_and_conditions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutItemOriginalPrice_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_original_price_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutItemPrices_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_confirm_and_purchase_prices_in_us_dollar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutItemSubTotal_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_label_subtotal);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutItemTaxes_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_label_tax);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutItemTotalDiscount_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_total_discount_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutItemTotalTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_confirm_and_purchase_label_total_order_price);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutOfficialCardTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_payment_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutPaymentErrorCreditCard_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.order_detail_credit_card_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutPaymentErrorDebitCard_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.order_detail_debit_card_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutPaymentErrorDisneyGiftCard_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.order_detail_disney_gift_card_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutPaymentErrorDisneyRewardRedemptionCard_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.payment_rewards_card);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutPaymentErrorDisneyVisaCard_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.payment_disney_visa_card);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutPaymentHeaderTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.payment_methods);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutPaymentTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.payment_method);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutPurchaseButton_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_confirm_and_purchase_btn_purchase);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutRetryButton_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_try_again);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_checkoutTitleScreen_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_confirm_and_purchase_screen_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationCurrentTimeDescription_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_order_confirmation_current_time);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationErrorBannerMessage_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_please_try_again);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationErrorBannerTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_something_went_wrong);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationExistingPurchaseHeaderTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_purchase_detail_screen_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationHeaderDisclaimer_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_order_confirmation_receipt_instructions_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationHeaderShowCode_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.show_this_code_as_you_exit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationHeaderThankYou_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_order_confirmation_receipt_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationHeaderTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanandgo_order_confirmation_screen_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationImDoneButton_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_order_confirmation_done_shopping);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationOrderIdDescription_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.order_confirmation_order_id_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationPaymentGift_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.order_detail_disney_gift_card_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationPaymentOriginalPrice_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_original_price_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationPaymentPrices_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_confirm_and_purchase_prices_in_us_dollar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationPaymentReward_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.review_disney_rewards_card_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationPaymentSubTotal_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_label_subtotal);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationPaymentTax_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_label_tax);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationPaymentTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.order_confirmation_payment_summary);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationPaymentTotalDiscount_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_total_discount_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationPaymentTotalPaymentDue_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_confirm_and_purchase_label_total_order_price);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationPurchasedDescription_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.order_confirmation_purchased_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationTotalItemsDescription_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.order_confirmation_total_items_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_confirmationTotalPriceDescription_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.order_confirmation_total_price_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_flashLightDetailError_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_scanner_flash_light_error_detail);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_flashLightTitleError_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_scanner_flash_light_error_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationValidatorLocationServiceOffCancelCta_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.dialog_cancel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationValidatorLocationServiceOffCta_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_enable_location_services);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationValidatorLocationServiceOffDetail_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_location_services_required_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationValidatorLocationServiceOffNavTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_location_services_required_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationValidatorLocationServiceOffSettingsCta_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.action_settings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationValidatorLocationServiceOffTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_location_services_required_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationValidatorLocationServicesNotInRangeCta_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_pricechecker_feature_disabled_cta);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationValidatorLocationServicesNotInRangeDefaultStore_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_location_services_default_store);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationValidatorLocationServicesNotInRangeTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_youre_too_far_away);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationValidatorPreciseLocationOffCta_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_precise_location_required_button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationValidatorPreciseLocationOffDetail_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_location_services_precise_required_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationValidatorPreciseLocationOffNavTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_precise_location_required_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_locationValidatorPreciseLocationOffTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_precise_location_required_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_manualEntryInvalidBarcodeText_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.please_enter_a_valid_barcode_number);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_maxQuantityError_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_item_max_quantity_exceeded);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_priceCheckerDialogCameraSettingsDismissCTA_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.dialog_cancel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_priceCheckerDialogCameraSettingsSettingsCTA_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.action_settings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_priceCheckerDialogCameraSettingsTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanner_not_available);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_priceCheckerDialogMMCCTA_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_pricechecker_add_item_to_bag);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_priceCheckerDialogMMCDescription_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_pricechecker_want_to_checkout_on_your_phone);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_priceCheckerDialogMMCDisclaimer_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_pricechecker_dialog_disclaimer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_priceCheckerErrorConnectivity_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scango_barcode_manual_scan_connectivity_issue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_priceCheckerErrorGettingPriceMessage_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_barcode_not_found);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_priceCheckerErrorGettingPriceTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_something_went_wrong_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_priceCheckerErrorGettingSettings_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_price_checker_error_getting_settings_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_priceCheckerFeatureDisabledScreenCopy_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_pricechecker_feature_disabled_copy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_priceCheckerFeatureDisabledScreenCta_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_pricechecker_feature_disabled_cta);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_priceCheckerFeatureDisabledScreenHeader_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_price_checker_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_priceCheckerFeatureDisabledScreenTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_pricechecker_feature_disabled_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_purchaseHistoryEmptyMessage_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_past_purchases_no_purchases_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_purchaseHistoryEmptyTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_past_purchases_no_purchases_here);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_purchaseHistoryHeader_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_past_purchases_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_purchaseHistoryViewDetailsCta_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_past_purchases_view_details);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_scannerCameraDetailError_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_scanner_camera_error_detail);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_scannerCameraTitleError_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_scanner_camera_error_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListPurchaseHistoryCta_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_purchase_history_button_text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListScreenHeader_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_selection_screen_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftCloseIcon_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_close_icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftCollapseLocationsIcon_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_collapse_locations_icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftCollapseLocationsTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_collapse_locations_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftErrorCta_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_error_cta);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftErrorMessage_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_error_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftErrorTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_error_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftExpandLocationsIcon_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_expand_locations_icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftExpandLocationsTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_expand_locations_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftNeedHelpLearnMoreIcon_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_learn_more_icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftNeedHelpLearnMoreLabel_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_learn_more_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftNeedHelpPurchaseHistoryIcon_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_purchase_history_icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftNeedHelpPurchaseHistoryLabel_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_purchase_history_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftNeedHelpTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_need_help_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftNeedHelpTutorialIcon_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_tutorial_icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftNeedHelpTutorialLabel_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_tutorial_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftOtherParticipantStoresTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_title_non_participant);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftParticipantStoresDescription_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_description);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftParticipantStoresTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_title_participant);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftSavedItemsDialogMessage_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_saved_items_dialog_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftSavedItemsDialogNoCTA_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_saved_items_dialog_no_cta);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftSavedItemsDialogTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_saved_items_dialog_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftSavedItemsDialogYesCTA_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_saved_items_dialog_yes_cta);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftStoreCardStartScanningCTA_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_start_scanning_cta);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftTitle_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_storeListUpLiftYouAreHereLabel_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_store_list_uplift_you_are_here_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_titleSectionStoresNearMe_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_title_section_stores_near_me);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_toastAddItemCtaItemAdded_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_add_item_toast_cta_item_added);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_toastAddItemCta_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_add_item_toast_cta);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_toastAddItemDisclaimerText_$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_add_item_toast_disclaimer_text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy_delegate$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        ScanAndGoCopy.Screens screens;
        ScanAndGoCopy remoteCopy = scanAndGoCopyProviderImpl.repository.getRemoteCopy();
        if (remoteCopy == null || (screens = remoteCopy.getScreens()) == null) {
            return null;
        }
        return screens.getAddItem();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String bagCellQuantity$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl, int i) {
        String string = scanAndGoCopyProviderImpl.context.getString(R.string.scanngo_confirm_and_purchase_quantity_label, Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScanAndGoCopy.BagScreenCopy bagCopy_delegate$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        ScanAndGoCopy.Screens screens;
        ScanAndGoCopy remoteCopy = scanAndGoCopyProviderImpl.repository.getRemoteCopy();
        if (remoteCopy == null || (screens = remoteCopy.getScreens()) == null) {
            return null;
        }
        return screens.getBag();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String bagMaxQuantityReachedMessage$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl, int i) {
        String string = scanAndGoCopyProviderImpl.context.getString(R.string.scanngo_bag_item_max_quantity_reached_message, Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String barcodeLengthManualEnterCode$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.barcode_length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String barcodeLengthManualEnterCode$lambda$1(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.barcode_length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String checkoutConfirmationPaymentItemCount$lambda$1(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl, int i) {
        String quantityString = scanAndGoCopyProviderImpl.context.getResources().getQuantityString(R.plurals.checkout_items, i, Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScanAndGoCopy.CheckoutScreenCopy checkoutCopy_delegate$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        ScanAndGoCopy.Screens screens;
        ScanAndGoCopy remoteCopy = scanAndGoCopyProviderImpl.repository.getRemoteCopy();
        if (remoteCopy == null || (screens = remoteCopy.getScreens()) == null) {
            return null;
        }
        return screens.getCheckout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy_delegate$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        ScanAndGoCopy.Screens screens;
        ScanAndGoCopy remoteCopy = scanAndGoCopyProviderImpl.repository.getRemoteCopy();
        if (remoteCopy == null || (screens = remoteCopy.getScreens()) == null) {
            return null;
        }
        return screens.getConfirmation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String confirmationPaymentCardFormat$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl, String str) {
        String string = scanAndGoCopyProviderImpl.context.getString(R.string.order_confirmation_ending_in_number, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String confirmationPaymentItemCount$lambda$1(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl, int i) {
        String quantityString = scanAndGoCopyProviderImpl.context.getResources().getQuantityString(R.plurals.checkout_items, i);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String confirmationPaymentPlacedOn$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl, String str) {
        String string = scanAndGoCopyProviderImpl.context.getString(R.string.order_confirmation_payment_place_on, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final ScanAndGoCopy.AddItemScreensCopy getAddItemToBagCopy() {
        return (ScanAndGoCopy.AddItemScreensCopy) this.addItemToBagCopy.getValue();
    }

    private final ScanAndGoCopy.BagScreenCopy getBagCopy() {
        return (ScanAndGoCopy.BagScreenCopy) this.bagCopy.getValue();
    }

    private final ScanAndGoCopy.CheckoutScreenCopy getCheckoutCopy() {
        return (ScanAndGoCopy.CheckoutScreenCopy) this.checkoutCopy.getValue();
    }

    private final ScanAndGoCopy.ConfirmationScreenCopy getConfirmationCopy() {
        return (ScanAndGoCopy.ConfirmationScreenCopy) this.confirmationCopy.getValue();
    }

    private final ScanAndGoCopy.LocationValidatorCopy getLocationValidatorCopy() {
        return (ScanAndGoCopy.LocationValidatorCopy) this.locationValidatorCopy.getValue();
    }

    private final ScanAndGoCopy.OrderSummaryScreenCopy getOrderSummaryCopy() {
        return (ScanAndGoCopy.OrderSummaryScreenCopy) this.orderSummaryCopy.getValue();
    }

    private final ScanAndGoCopy.PriceCheckerScreensCopy getPriceCheckerCopy() {
        return (ScanAndGoCopy.PriceCheckerScreensCopy) this.priceCheckerCopy.getValue();
    }

    private final String getPriceCheckerDialogMMCCTA() {
        ScanAndGoCopy.PriceCheckerScreensCopy.PriceCheckToast toast;
        ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
        return y.f((priceCheckerCopy == null || (toast = priceCheckerCopy.getToast()) == null) ? null : toast.getCta(), new Function0() { // from class: k60.o5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_priceCheckerDialogMMCCTA_$lambda$0(this.a);
            }
        });
    }

    private final String getPriceCheckerDialogMMCDescription() {
        ScanAndGoCopy.PriceCheckerScreensCopy.PriceCheckToast toast;
        ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
        return y.f((priceCheckerCopy == null || (toast = priceCheckerCopy.getToast()) == null) ? null : toast.getDetailText(), new Function0() { // from class: k60.v
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_priceCheckerDialogMMCDescription_$lambda$0(this.a);
            }
        });
    }

    private final String getPriceCheckerDialogMMCDisclaimer() {
        ScanAndGoCopy.PriceCheckerScreensCopy.PriceCheckToast toast;
        ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
        return y.f((priceCheckerCopy == null || (toast = priceCheckerCopy.getToast()) == null) ? null : toast.getDisclaimerText(), new Function0() { // from class: k60.g3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_priceCheckerDialogMMCDisclaimer_$lambda$0(this.a);
            }
        });
    }

    private final String getPriceCheckerDialogMMCIcon() {
        ScanAndGoCopy.PriceCheckerScreensCopy.PriceCheckToast toast;
        ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
        return y.f((priceCheckerCopy == null || (toast = priceCheckerCopy.getToast()) == null) ? null : toast.getIcon(), new Function0() { // from class: k60.n3
            public final Object invoke() {
                return PeptasiaIconsKt.MOBILE_CHECKOUT;
            }
        });
    }

    private final ScanAndGoCopy.PurchaseHistory getPurchaseHistory() {
        return (ScanAndGoCopy.PurchaseHistory) this.purchaseHistory.getValue();
    }

    private final ScanAndGoCopy.ScannerErrors getScannerErrors() {
        return (ScanAndGoCopy.ScannerErrors) this.scannerErrors.getValue();
    }

    private final ScanAndGoCopy.StoreListUpLiftCopy getStoreListUpLiftCopy() {
        return (ScanAndGoCopy.StoreListUpLiftCopy) this.storeListUpLiftCopy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getStoreListUpLiftStoreCardOperatingHourLabel$lambda$0(String str) {
        return str;
    }

    private final ScanAndGoCopy.StoreSelection getStoreSelection() {
        return (ScanAndGoCopy.StoreSelection) this.storeSelection.getValue();
    }

    private final String getString(int resId) {
        String string = this.context.getString(resId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final String getToastAddItemCta() {
        ScanAndGoCopy.AddItemScreensCopy.Toast toast;
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        return y.f((addItemToBagCopy == null || (toast = addItemToBagCopy.getToast()) == null) ? null : toast.getCta(), new Function0() { // from class: k60.h4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_toastAddItemCta_$lambda$0(this.a);
            }
        });
    }

    private final String getToastAddItemDisclaimerText() {
        ScanAndGoCopy.AddItemScreensCopy.Toast toast;
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        return y.f((addItemToBagCopy == null || (toast = addItemToBagCopy.getToast()) == null) ? null : toast.getDisclaimerText(), new Function0() { // from class: k60.d0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_toastAddItemDisclaimerText_$lambda$0(this.a);
            }
        });
    }

    private final List<ScanAndGoCopy.TutorialSteps> getTutorialSteps() {
        return (List) this.tutorialSteps.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String loadingProductDetails$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_price_checker_checking_price);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScanAndGoCopy.LocationValidatorCopy locationValidatorCopy_delegate$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        ScanAndGoCopy.Screens screens;
        ScanAndGoCopy remoteCopy = scanAndGoCopyProviderImpl.repository.getRemoteCopy();
        if (remoteCopy == null || (screens = remoteCopy.getScreens()) == null) {
            return null;
        }
        return screens.getLocationValidator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String locationValidatorLocationServicesNotInRangeDetail$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl, String str) {
        Context context = scanAndGoCopyProviderImpl.context;
        int i = R.string.scanngo_please_move_closer_to_the_store_and_try_again;
        if (str == null) {
            str = "";
        }
        String string = context.getString(i, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScanAndGoCopy.OrderSummaryScreenCopy orderSummaryCopy_delegate$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        ScanAndGoCopy.Screens screens;
        ScanAndGoCopy remoteCopy = scanAndGoCopyProviderImpl.repository.getRemoteCopy();
        if (remoteCopy == null || (screens = remoteCopy.getScreens()) == null) {
            return null;
        }
        return screens.getOrderSummary();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String placeholderManualEnterCode$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.enter_barcode_number_hint);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String placeholderManualEnterCode$lambda$1(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.enter_barcode_number_hint);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy_delegate$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        ScanAndGoCopy.Screens screens;
        ScanAndGoCopy remoteCopy = scanAndGoCopyProviderImpl.repository.getRemoteCopy();
        if (remoteCopy == null || (screens = remoteCopy.getScreens()) == null) {
            return null;
        }
        return screens.getPriceChecker();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String priceCheckerDialogCameraSettingsMessage$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl, String str) {
        String string = scanAndGoCopyProviderImpl.context.getString(R.string.scanner_not_available_message, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScanAndGoCopy.PurchaseHistory purchaseHistory_delegate$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        ScanAndGoCopy.Screens screens;
        ScanAndGoCopy remoteCopy = scanAndGoCopyProviderImpl.repository.getRemoteCopy();
        if (remoteCopy == null || (screens = remoteCopy.getScreens()) == null) {
            return null;
        }
        return screens.getPurchaseHistory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String scanBarcodeManualEnterCode$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scan_barcode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String scanBarcodeManualEnterCode$lambda$1(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scan_barcode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScanAndGoCopy.ScannerErrors scannerErrors_delegate$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        ScanAndGoCopy.Screens screens;
        ScanAndGoCopy remoteCopy = scanAndGoCopyProviderImpl.repository.getRemoteCopy();
        if (remoteCopy == null || (screens = remoteCopy.getScreens()) == null) {
            return null;
        }
        return screens.getScannerErrors();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy_delegate$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        ScanAndGoCopy.Screens screens;
        ScanAndGoCopy remoteCopy = scanAndGoCopyProviderImpl.repository.getRemoteCopy();
        if (remoteCopy == null || (screens = remoteCopy.getScreens()) == null) {
            return null;
        }
        return screens.getStoreListUpLift();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScanAndGoCopy.StoreSelection storeSelection_delegate$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        ScanAndGoCopy.Screens screens;
        ScanAndGoCopy remoteCopy = scanAndGoCopyProviderImpl.repository.getRemoteCopy();
        if (remoteCopy == null || (screens = remoteCopy.getScreens()) == null) {
            return null;
        }
        return screens.getStoreSelection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String submitCTAManualEnterCode$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.submit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String submitCTAManualEnterCode$lambda$1(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.submit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String textManualEnterCode$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.enter_the_barcode_number_text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String textManualEnterCode$lambda$1(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.enter_the_barcode_number_text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String titleManualEnterCode$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.enter_barcode_number);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String titleManualEnterCode$lambda$1(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.enter_barcode_number);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String titleScanner$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_price_checker_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String titleScanner$lambda$1(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_scanner_scan);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List tutorialSteps_delegate$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        ScanAndGoCopy.Screens screens;
        ScanAndGoCopy.TutorialScreenCopy tutorial;
        ScanAndGoCopy remoteCopy = scanAndGoCopyProviderImpl.repository.getRemoteCopy();
        List<ScanAndGoCopy.TutorialSteps> pages = (remoteCopy == null || (screens = remoteCopy.getScreens()) == null || (tutorial = screens.getTutorial()) == null) ? null : tutorial.getPages();
        return pages == null ? CollectionsKt.emptyList() : pages;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String typeBarcodeManually$lambda$0(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_scanner_type_in_barcode_number);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String typeBarcodeManually$lambda$1(ScanAndGoCopyProviderImpl scanAndGoCopyProviderImpl) {
        return scanAndGoCopyProviderImpl.getString(R.string.scanngo_scanner_type_in_barcode_number);
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String bagCellQuantity(final int quantity) {
        ScanAndGoCopy.BagScreenCopy.CellCopy cell;
        String quantity2;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (cell = bagCopy.getCell()) == null || (quantity2 = cell.getQuantity()) == null) ? null : StringsKt.replace$default(quantity2, REPLACE_MAX_QUANTITY_COPY, String.valueOf(quantity), false, 4, (Object) null), new Function0() { // from class: k60.l5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.bagCellQuantity$lambda$0(this.a, quantity);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String bagMaxQuantityReachedMessage(final int quantity) {
        ScanAndGoCopy.BagScreenCopy.BagItemCopy item;
        String maxQuantityMessage;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (item = bagCopy.getItem()) == null || (maxQuantityMessage = item.getMaxQuantityMessage()) == null) ? null : StringsKt.replace$default(maxQuantityMessage, REPLACE_MAX_QUANTITY_COPY, String.valueOf(quantity), false, 4, (Object) null), new Function0() { // from class: k60.x
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.bagMaxQuantityReachedMessage$lambda$0(this.a, quantity);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String barcodeLengthManualEnterCode(boolean isPriceChecker) {
        ScanAndGoCopy.ManualEntryScreenCopy manualEntry;
        ScanAndGoCopy.ManualEntryScreenCopy manualEntry2;
        String barcodeLength = null;
        if (isPriceChecker) {
            ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
            if (priceCheckerCopy != null && (manualEntry2 = priceCheckerCopy.getManualEntry()) != null) {
                barcodeLength = manualEntry2.getBarcodeLength();
            }
            return y.f(barcodeLength, new Function0() { // from class: k60.x3
                public final Object invoke() {
                    return ScanAndGoCopyProviderImpl.barcodeLengthManualEnterCode$lambda$0(this.a);
                }
            });
        }
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        if (addItemToBagCopy != null && (manualEntry = addItemToBagCopy.getManualEntry()) != null) {
            barcodeLength = manualEntry.getBarcodeLength();
        }
        return y.f(barcodeLength, new Function0() { // from class: k60.y3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.barcodeLengthManualEnterCode$lambda$1(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String checkoutConfirmationPaymentItemCount(final int numberOfItems) {
        String itemCount;
        String strReplace$default;
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        String str = null;
        if (checkoutCopy != null && (itemCount = checkoutCopy.getItemCount()) != null && (strReplace$default = StringsKt.replace$default(itemCount, REPLACE_PAYMENT_ITEM_COUNT, String.valueOf(numberOfItems), false, 4, (Object) null)) != null && CONTAINS_INTEGER_REGEX.containsMatchIn(strReplace$default)) {
            str = strReplace$default;
        }
        return y.f(str, new Function0() { // from class: k60.r0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.checkoutConfirmationPaymentItemCount$lambda$1(this.a, numberOfItems);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String checkoutErrorPayment(@NotNull String typePayment) {
        ScanAndGoCopy.CheckoutScreenCopy.Errors errors;
        String payment;
        Intrinsics.checkNotNullParameter(typePayment, "typePayment");
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f((checkoutCopy == null || (errors = checkoutCopy.getErrors()) == null || (payment = errors.getPayment()) == null) ? null : StringsKt.replace$default(payment, REPLACE_CARD_PAYMENT_COPY, typePayment, false, 4, (Object) null), new Function0() { // from class: k60.w3
            public final Object invoke() {
                return this.a.getCheckoutErrorOrderError();
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String checkoutTooFarLocationSubHeader(@Nullable String storeName) {
        Context context = this.context;
        int i = R.string.scanngo_please_move_closer_to_the_store_and_try_again_checkout;
        if (storeName == null) {
            storeName = "";
        }
        String string = context.getString(i, storeName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String confirmationPaymentCardFormat(@NotNull String endingNumber) {
        final String str;
        String strReplace$default;
        ScanAndGoCopy.ConfirmationPaymentCopy payment;
        String cardFormat;
        Intrinsics.checkNotNullParameter(endingNumber, "endingNumber");
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        if (confirmationCopy == null || (payment = confirmationCopy.getPayment()) == null || (cardFormat = payment.getCardFormat()) == null) {
            str = endingNumber;
            strReplace$default = null;
        } else {
            str = endingNumber;
            strReplace$default = StringsKt.replace$default(cardFormat, REPLACE_ENDING_NUMBER_COPY, str, false, 4, (Object) null);
        }
        return y.f(strReplace$default, new Function0() { // from class: k60.q4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.confirmationPaymentCardFormat$lambda$0(this.a, str);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String confirmationPaymentItemCount(final int numberOfItems) {
        ScanAndGoCopy.ConfirmationPaymentCopy payment;
        String itemCount;
        String strReplace$default;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        String str = null;
        if (confirmationCopy != null && (payment = confirmationCopy.getPayment()) != null && (itemCount = payment.getItemCount()) != null && (strReplace$default = StringsKt.replace$default(itemCount, REPLACE_PAYMENT_ITEM_COUNT, String.valueOf(numberOfItems), false, 4, (Object) null)) != null && CONTAINS_INTEGER_REGEX.containsMatchIn(strReplace$default)) {
            str = strReplace$default;
        }
        return y.f(str, new Function0() { // from class: k60.n0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.confirmationPaymentItemCount$lambda$1(this.a, numberOfItems);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String confirmationPaymentPlacedOn(long purchaseDate, @NotNull x time) {
        String strReplace$default;
        ScanAndGoCopy.ConfirmationPaymentCopy payment;
        String placedOn;
        Intrinsics.checkNotNullParameter(time, "time");
        final String strH = time.h(new Date(purchaseDate), getString(R.string.order_confirmation_payment_date_format));
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        if (confirmationCopy == null || (payment = confirmationCopy.getPayment()) == null || (placedOn = payment.getPlacedOn()) == null) {
            strReplace$default = null;
        } else {
            Intrinsics.checkNotNull(strH);
            strReplace$default = StringsKt.replace$default(placedOn, REPLACE_PLACED_ON_DATE_COPY, strH, false, 4, (Object) null);
        }
        return y.f(strReplace$default, new Function0() { // from class: k60.f4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.confirmationPaymentPlacedOn$lambda$0(this.a, strH);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getAccessibilityBubbleBag(int numberOfItems) {
        String string = this.context.getString(R.string.scanngo_accessibility_items_in_bag, Integer.valueOf(numberOfItems));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getAccessibilityBubbleBagIconRole() {
        return getString(R.string.scanngo_accessibility_go_to_the_bag);
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getAccessibilityForRemoveItemButton(@NotNull String productName) {
        Intrinsics.checkNotNullParameter(productName, "productName");
        return getBagDialogConfirmationRemoveItemRemove() + " " + productName;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getAddItemBarcodeNotFound() {
        ScanAndGoCopy.AddItemErrors addItemErrors;
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        return y.f((addItemToBagCopy == null || (addItemErrors = addItemToBagCopy.getAddItemErrors()) == null) ? null : addItemErrors.getBarcodeNotFound(), new Function0() { // from class: k60.p6
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_addItemBarcodeNotFound_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getAddItemConnectivityError() {
        ScanAndGoCopy.AddItemErrors addItemErrors;
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        return y.f((addItemToBagCopy == null || (addItemErrors = addItemToBagCopy.getAddItemErrors()) == null) ? null : addItemErrors.getConnectivity(), new Function0() { // from class: k60.b1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_addItemConnectivityError_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getAddItemErrorsTitle() {
        ScanAndGoCopy.AddItemErrors addItemErrors;
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        return y.f((addItemToBagCopy == null || (addItemErrors = addItemToBagCopy.getAddItemErrors()) == null) ? null : addItemErrors.getTitle(), new Function0() { // from class: k60.n
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_addItemErrorsTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getAddingToBag() {
        ScanAndGoCopy.ScannerScreenCopy scanner;
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        return y.f((addItemToBagCopy == null || (scanner = addItemToBagCopy.getScanner()) == null) ? null : scanner.getLoaderText(), new Function0() { // from class: k60.z3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_addingToBag_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getAlcoholTobaccoError() {
        ScanAndGoCopy.AddItemErrors addItemErrors;
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        return y.f((addItemToBagCopy == null || (addItemErrors = addItemToBagCopy.getAddItemErrors()) == null) ? null : addItemErrors.getAlcoholOrTobacco(), new Function0() { // from class: k60.k3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_alcoholTobaccoError_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagCellDeleteCTA() {
        ScanAndGoCopy.BagScreenCopy.CellCopy cell;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (cell = bagCopy.getCell()) == null) ? null : cell.getDeleteCTA(), new Function0() { // from class: k60.k6
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagCellDeleteCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagCellSwipeToDeleteCTA() {
        ScanAndGoCopy.BagScreenCopy.CellCopy cell;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (cell = bagCopy.getCell()) == null) ? null : cell.getSwipeToDeleteCTA(), new Function0() { // from class: k60.r3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagCellSwipeToDeleteCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagCheckout() {
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f(bagCopy != null ? bagCopy.getCheckout() : null, new Function0() { // from class: k60.m0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagCheckout_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagDialogConfirmationRemoveItemCancel() {
        ScanAndGoCopy.BagScreenCopy.RemoveDialogCopy removeItemDialog;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (removeItemDialog = bagCopy.getRemoveItemDialog()) == null) ? null : removeItemDialog.getCancelCTA(), new Function0() { // from class: k60.p2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagDialogConfirmationRemoveItemCancel_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagDialogConfirmationRemoveItemDismissIcon() {
        ScanAndGoCopy.BagScreenCopy.RemoveDialogCopy removeItemDialog;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (removeItemDialog = bagCopy.getRemoveItemDialog()) == null) ? null : removeItemDialog.getDismissIcon(), new Function0() { // from class: k60.d2
            public final Object invoke() {
                return PeptasiaIconsKt.CONFIRMATION_DIALOG_CLOSE_ICON;
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagDialogConfirmationRemoveItemRemove() {
        ScanAndGoCopy.BagScreenCopy.RemoveDialogCopy removeItemDialog;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (removeItemDialog = bagCopy.getRemoveItemDialog()) == null) ? null : removeItemDialog.getRemoveCTA(), new Function0() { // from class: k60.i0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagDialogConfirmationRemoveItemRemove_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagDialogConfirmationRemoveItemTitle() {
        ScanAndGoCopy.BagScreenCopy.RemoveDialogCopy removeItemDialog;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (removeItemDialog = bagCopy.getRemoveItemDialog()) == null) ? null : removeItemDialog.getTitle(), new Function0() { // from class: k60.i6
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagDialogConfirmationRemoveItemTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagDiscountsWillBeShownAtCheckout() {
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f(bagCopy != null ? bagCopy.getDisclaimer() : null, new Function0() { // from class: k60.i2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagDiscountsWillBeShownAtCheckout_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagEmptyDescription() {
        ScanAndGoCopy.BagScreenCopy.BagEmptyCopy empty;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (empty = bagCopy.getEmpty()) == null) ? null : empty.getDescription(), new Function0() { // from class: k60.c
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagEmptyDescription_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagEmptyScanCTA() {
        ScanAndGoCopy.BagScreenCopy.BagEmptyCopy empty;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (empty = bagCopy.getEmpty()) == null) ? null : empty.getScanCTA(), new Function0() { // from class: k60.l1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagEmptyScanCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagEmptyTitle() {
        ScanAndGoCopy.BagScreenCopy.BagEmptyCopy empty;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (empty = bagCopy.getEmpty()) == null) ? null : empty.getTitle(), new Function0() { // from class: k60.n4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagEmptyTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagEmptyViewTutorial() {
        ScanAndGoCopy.BagScreenCopy.BagEmptyCopy empty;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (empty = bagCopy.getEmpty()) == null) ? null : empty.getViewTutorial(), new Function0() { // from class: k60.b0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagEmptyViewTutorial_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagErrorsFindAnotherStoreCta() {
        ScanAndGoCopy.BagScreenCopy.BagErrorsCopy bagErrors;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (bagErrors = bagCopy.getBagErrors()) == null) ? null : bagErrors.getRetryMessage(), new Function0() { // from class: k60.m4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagErrorsFindAnotherStoreCta_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagErrorsLocationNotAvailable() {
        ScanAndGoCopy.BagScreenCopy.BagErrorsCopy bagErrors;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (bagErrors = bagCopy.getBagErrors()) == null) ? null : bagErrors.getLocationNotAvailable(), new Function0() { // from class: k60.d1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagErrorsLocationNotAvailable_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagErrorsLocationPermissionDenied() {
        ScanAndGoCopy.BagScreenCopy.BagErrorsCopy bagErrors;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (bagErrors = bagCopy.getBagErrors()) == null) ? null : bagErrors.getLocationPermissionDenied(), new Function0() { // from class: k60.u5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagErrorsLocationPermissionDenied_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagErrorsMessage() {
        ScanAndGoCopy.BagScreenCopy.BagErrorsCopy bagErrors;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (bagErrors = bagCopy.getBagErrors()) == null) ? null : bagErrors.getRetryMessage(), new Function0() { // from class: k60.o6
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagErrorsMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagErrorsPrivacyErrorMessage() {
        ScanAndGoCopy.BagScreenCopy.BagErrorsCopy bagErrors;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (bagErrors = bagCopy.getBagErrors()) == null) ? null : bagErrors.getPrivacyErrorMessage(), new Function0() { // from class: k60.n6
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagErrorsPrivacyErrorMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagErrorsPrivacyErrorTitle() {
        ScanAndGoCopy.BagScreenCopy.BagErrorsCopy bagErrors;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (bagErrors = bagCopy.getBagErrors()) == null) ? null : bagErrors.getPrivacyErrorTitle(), new Function0() { // from class: k60.l3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagErrorsPrivacyErrorTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagErrorsTitle() {
        ScanAndGoCopy.BagScreenCopy.BagErrorsCopy bagErrors;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (bagErrors = bagCopy.getBagErrors()) == null) ? null : bagErrors.getTitle(), new Function0() { // from class: k60.h6
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagErrorsTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @Nullable
    public String getBagFeesDisclaimer() {
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        if (bagCopy != null) {
            return bagCopy.getFeesDisclaimer();
        }
        return null;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagLeaveDialogConfirmCTA() {
        ScanAndGoCopy.BagScreenCopy.LeaveDialogCopy leaveDialog;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (leaveDialog = bagCopy.getLeaveDialog()) == null) ? null : leaveDialog.getConfirmCTA(), new Function0() { // from class: k60.s
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagLeaveDialogConfirmCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagLeaveDialogDenyCTA() {
        ScanAndGoCopy.BagScreenCopy.LeaveDialogCopy leaveDialog;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (leaveDialog = bagCopy.getLeaveDialog()) == null) ? null : leaveDialog.getDenyCTA(), new Function0() { // from class: k60.p
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagLeaveDialogDenyCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagLeaveDialogMessage() {
        ScanAndGoCopy.BagScreenCopy.LeaveDialogCopy leaveDialog;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (leaveDialog = bagCopy.getLeaveDialog()) == null) ? null : leaveDialog.getMessage(), new Function0() { // from class: k60.y1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagLeaveDialogMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagLeaveDialogTitle() {
        ScanAndGoCopy.BagScreenCopy.LeaveDialogCopy leaveDialog;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (leaveDialog = bagCopy.getLeaveDialog()) == null) ? null : leaveDialog.getTitle(), new Function0() { // from class: k60.x1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagLeaveDialogTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagLoadersAddItem() {
        ScanAndGoCopy.BagScreenCopy.LoadersCopy loaders;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (loaders = bagCopy.getLoaders()) == null) ? null : loaders.getAddItem(), new Function0() { // from class: k60.x0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagLoadersAddItem_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagLoadersCalculate() {
        ScanAndGoCopy.BagScreenCopy.LoadersCopy loaders;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (loaders = bagCopy.getLoaders()) == null) ? null : loaders.getCalculate(), new Function0() { // from class: k60.b2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagLoadersCalculate_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagNavBarTitle() {
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f(bagCopy != null ? bagCopy.getNavBarTitle() : null, new Function0() { // from class: k60.g2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagNavBarTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagRestoreDialogConfirmCTA() {
        ScanAndGoCopy.BagScreenCopy.RestoreDialogCopy restoreDialog;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (restoreDialog = bagCopy.getRestoreDialog()) == null) ? null : restoreDialog.getConfirmCTA(), new Function0() { // from class: k60.b3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagRestoreDialogConfirmCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagRestoreDialogDenyCTA() {
        ScanAndGoCopy.BagScreenCopy.RestoreDialogCopy restoreDialog;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (restoreDialog = bagCopy.getRestoreDialog()) == null) ? null : restoreDialog.getDenyCTA(), new Function0() { // from class: k60.s4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagRestoreDialogDenyCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagRestoreDialogMessage() {
        ScanAndGoCopy.BagScreenCopy.RestoreDialogCopy restoreDialog;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (restoreDialog = bagCopy.getRestoreDialog()) == null) ? null : restoreDialog.getMessage(), new Function0() { // from class: k60.w0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagRestoreDialogMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagRestoreDialogTitle() {
        ScanAndGoCopy.BagScreenCopy.RestoreDialogCopy restoreDialog;
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f((bagCopy == null || (restoreDialog = bagCopy.getRestoreDialog()) == null) ? null : restoreDialog.getTitle(), new Function0() { // from class: k60.x2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagRestoreDialogTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagScanCTA() {
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f(bagCopy != null ? bagCopy.getScanCTA() : null, new Function0() { // from class: k60.j5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagScanCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagSubtotal() {
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f(bagCopy != null ? bagCopy.getSubtotal() : null, new Function0() { // from class: k60.m5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagSubtotal_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBagWhereIsMyDiscount() {
        ScanAndGoCopy.BagScreenCopy bagCopy = getBagCopy();
        return y.f(bagCopy != null ? bagCopy.getWhereIsMyDiscount() : null, new Function0() { // from class: k60.o2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_bagWhereIsMyDiscount_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getBubbleBagIcon() {
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        return y.f(addItemToBagCopy != null ? addItemToBagCopy.getBubbleBagIcon() : null, new Function0() { // from class: k60.h1
            public final Object invoke() {
                return PeptasiaIconsKt.SHOPPING_BAG;
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutDiscountTitle() {
        ScanAndGoCopy.CheckoutScreenCopy.Discount discount;
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f((checkoutCopy == null || (discount = checkoutCopy.getDiscount()) == null) ? null : discount.getTitle(), new Function0() { // from class: k60.z0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutDiscountTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutErrorDescription() {
        ScanAndGoCopy.CheckoutScreenCopy.Errors errors;
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f((checkoutCopy == null || (errors = checkoutCopy.getErrors()) == null) ? null : errors.getDescription(), new Function0() { // from class: k60.a6
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutErrorDescription_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutErrorMessage() {
        ScanAndGoCopy.CheckoutScreenCopy.Errors errors;
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f((checkoutCopy == null || (errors = checkoutCopy.getErrors()) == null) ? null : errors.getMessage(), new Function0() { // from class: k60.f0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutErrorMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutErrorOrderError() {
        ScanAndGoCopy.CheckoutScreenCopy.Errors errors;
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f((checkoutCopy == null || (errors = checkoutCopy.getErrors()) == null) ? null : errors.getOrderError(), new Function0() { // from class: k60.e1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutErrorOrderError_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutErrorSecondaryButton() {
        ScanAndGoCopy.CheckoutScreenCopy.Errors errors;
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f((checkoutCopy == null || (errors = checkoutCopy.getErrors()) == null) ? null : errors.getCta(), new Function0() { // from class: k60.r
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutErrorSecondaryButton_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutErrorSessionExpired() {
        ScanAndGoCopy.CheckoutScreenCopy.Errors errors;
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f((checkoutCopy == null || (errors = checkoutCopy.getErrors()) == null) ? null : errors.getSessionExpired(), new Function0() { // from class: k60.w
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutErrorSessionExpired_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutErrorTitle() {
        ScanAndGoCopy.CheckoutScreenCopy.Errors errors;
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f((checkoutCopy == null || (errors = checkoutCopy.getErrors()) == null) ? null : errors.getTitle(), new Function0() { // from class: k60.o1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutErrorTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutErrorTryAgain() {
        ScanAndGoCopy.CheckoutScreenCopy.Errors errors;
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f((checkoutCopy == null || (errors = checkoutCopy.getErrors()) == null) ? null : errors.getTryAgain(), new Function0() { // from class: k60.x5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutErrorTryAgain_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutFeesSectionTitle() {
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f(checkoutCopy != null ? checkoutCopy.getFeesSectionTitle() : null, new Function0() { // from class: k60.k0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutFeesSectionTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutGetTermsAndConditions() {
        ScanAndGoCopy.CheckoutScreenCopy.Discount discount;
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f((checkoutCopy == null || (discount = checkoutCopy.getDiscount()) == null) ? null : discount.getDescription(), new Function0() { // from class: k60.l4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutGetTermsAndConditions_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutGetTermsAndConditionsTitleTermsOfUse() {
        ScanAndGoCopy.CheckoutScreenCopy.Discount discount;
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f((checkoutCopy == null || (discount = checkoutCopy.getDiscount()) == null) ? null : discount.getTermsAndConditionsRange(), new Function0() { // from class: k60.a4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutGetTermsAndConditionsTitleTermsOfUse_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutItemOriginalPrice() {
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f(checkoutCopy != null ? checkoutCopy.getOriginalPrice() : null, new Function0() { // from class: k60.f1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutItemOriginalPrice_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutItemPrices() {
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f(checkoutCopy != null ? checkoutCopy.getPrices() : null, new Function0() { // from class: k60.e6
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutItemPrices_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutItemSubTotal() {
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f(checkoutCopy != null ? checkoutCopy.getSubTotal() : null, new Function0() { // from class: k60.h5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutItemSubTotal_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutItemTaxes() {
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f(checkoutCopy != null ? checkoutCopy.getTaxes() : null, new Function0() { // from class: k60.c4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutItemTaxes_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutItemTotalDiscount() {
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f(checkoutCopy != null ? checkoutCopy.getTotalDiscount() : null, new Function0() { // from class: k60.p5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutItemTotalDiscount_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutItemTotalTitle() {
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f(checkoutCopy != null ? checkoutCopy.getTotalTitle() : null, new Function0() { // from class: k60.x4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutItemTotalTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutLocationServicesRequiredButton() {
        return getString(R.string.scanngo_location_services_required_button_checkout);
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutLocationServicesRequiredHeader() {
        return getString(R.string.scanngo_location_services_required_title);
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutLocationServicesRequiredSubHeader() {
        return getString(R.string.scanngo_location_services_required_message_checkout);
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutLocationServicesRequiredTitle() {
        return getString(R.string.scanngo_location_services_required_title);
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutOfficialCardTitle() {
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f(checkoutCopy != null ? checkoutCopy.getOfficialCardTitle() : null, new Function0() { // from class: k60.a3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutOfficialCardTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutPaymentErrorCreditCard() {
        ScanAndGoCopy.CheckoutScreenCopy.PaymentTypes payments;
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f((checkoutCopy == null || (payments = checkoutCopy.getPayments()) == null) ? null : payments.getCreditCard(), new Function0() { // from class: k60.k1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutPaymentErrorCreditCard_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutPaymentErrorDebitCard() {
        ScanAndGoCopy.CheckoutScreenCopy.PaymentTypes payments;
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f((checkoutCopy == null || (payments = checkoutCopy.getPayments()) == null) ? null : payments.getDebitCard(), new Function0() { // from class: k60.q2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutPaymentErrorDebitCard_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutPaymentErrorDisneyGiftCard() {
        ScanAndGoCopy.CheckoutScreenCopy.PaymentTypes payments;
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f((checkoutCopy == null || (payments = checkoutCopy.getPayments()) == null) ? null : payments.getDisneyGiftCard(), new Function0() { // from class: k60.w2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutPaymentErrorDisneyGiftCard_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutPaymentErrorDisneyRewardRedemptionCard() {
        ScanAndGoCopy.CheckoutScreenCopy.PaymentTypes payments;
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f((checkoutCopy == null || (payments = checkoutCopy.getPayments()) == null) ? null : payments.getDisneyRewardsRedemptionCard(), new Function0() { // from class: k60.a0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutPaymentErrorDisneyRewardRedemptionCard_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutPaymentErrorDisneyVisaCard() {
        ScanAndGoCopy.CheckoutScreenCopy.PaymentTypes payments;
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f((checkoutCopy == null || (payments = checkoutCopy.getPayments()) == null) ? null : payments.getDisneyVisaCard(), new Function0() { // from class: k60.s5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutPaymentErrorDisneyVisaCard_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutPaymentHeaderTitle() {
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f(checkoutCopy != null ? checkoutCopy.getPaymentHeaderTitle() : null, new Function0() { // from class: k60.u1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutPaymentHeaderTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutPaymentTitle() {
        ScanAndGoCopy.CheckoutScreenCopy.PaymentTypes payments;
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f((checkoutCopy == null || (payments = checkoutCopy.getPayments()) == null) ? null : payments.getPaymentTitle(), new Function0() { // from class: k60.j3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutPaymentTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutPreciseLocationButton() {
        return getString(R.string.scanngo_precise_location_required_button);
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutPreciseLocationHeader() {
        return getString(R.string.scanngo_precise_location_required_message);
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutPreciseLocationSubHeader() {
        return getString(R.string.scanngo_location_services_precise_required_message_checkout);
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutPreciseLocationTitle() {
        return getString(R.string.scanngo_precise_location_required_title);
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutPurchaseButton() {
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f(checkoutCopy != null ? checkoutCopy.getPurchaseButton() : null, new Function0() { // from class: k60.r1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutPurchaseButton_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutRetryButton() {
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f(checkoutCopy != null ? checkoutCopy.getRetryButton() : null, new Function0() { // from class: k60.t
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutRetryButton_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutTitleScreen() {
        ScanAndGoCopy.CheckoutScreenCopy checkoutCopy = getCheckoutCopy();
        return y.f(checkoutCopy != null ? checkoutCopy.getTitle() : null, new Function0() { // from class: k60.f6
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_checkoutTitleScreen_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutTooFarLocationButton() {
        return getString(R.string.close_button);
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutTooFarLocationHeader() {
        return getString(R.string.scanngo_youre_too_far_away);
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutVisaNoSelectedDiscountRemainder() {
        return this.checkoutVisaNoSelectedDiscountRemainder;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getCheckoutVisaUnSelectedDiscountRemovalReminder() {
        return this.checkoutVisaUnSelectedDiscountRemovalReminder;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationCurrentTimeDescription() {
        ScanAndGoCopy.ConfirmationDescriptionCopy description;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f((confirmationCopy == null || (description = confirmationCopy.getDescription()) == null) ? null : description.getCurrentTime(), new Function0() { // from class: k60.z
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationCurrentTimeDescription_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationErrorBannerMessage() {
        ScanAndGoCopy.ConfirmationErrorBannerCopy errorBanner;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f((confirmationCopy == null || (errorBanner = confirmationCopy.getErrorBanner()) == null) ? null : errorBanner.getDetail(), new Function0() { // from class: k60.m2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationErrorBannerMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationErrorBannerTitle() {
        ScanAndGoCopy.ConfirmationErrorBannerCopy errorBanner;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f((confirmationCopy == null || (errorBanner = confirmationCopy.getErrorBanner()) == null) ? null : errorBanner.getTitle(), new Function0() { // from class: k60.q5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationErrorBannerTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationExistingPurchaseHeaderTitle() {
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f(confirmationCopy != null ? confirmationCopy.getOrderDetailTitle() : null, new Function0() { // from class: k60.e
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationExistingPurchaseHeaderTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationHeaderDisclaimer() {
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f(confirmationCopy != null ? confirmationCopy.getHeaderDisclaimer() : null, new Function0() { // from class: k60.b6
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationHeaderDisclaimer_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationHeaderShowCode() {
        ScanAndGoCopy.ConfirmationHeaderCopy header;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f((confirmationCopy == null || (header = confirmationCopy.getHeader()) == null) ? null : header.getShowThisCode(), new Function0() { // from class: k60.s3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationHeaderShowCode_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationHeaderThankYou() {
        ScanAndGoCopy.ConfirmationHeaderCopy header;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f((confirmationCopy == null || (header = confirmationCopy.getHeader()) == null) ? null : header.getThankYou(), new Function0() { // from class: k60.t1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationHeaderThankYou_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationHeaderTitle() {
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f(confirmationCopy != null ? confirmationCopy.getTitle() : null, new Function0() { // from class: k60.h2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationHeaderTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationImDoneButton() {
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f(confirmationCopy != null ? confirmationCopy.getImDoneButton() : null, new Function0() { // from class: k60.o0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationImDoneButton_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationOrderIdDescription() {
        ScanAndGoCopy.ConfirmationDescriptionCopy description;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f((confirmationCopy == null || (description = confirmationCopy.getDescription()) == null) ? null : description.getOrderId(), new Function0() { // from class: k60.p0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationOrderIdDescription_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationPaymentGift() {
        ScanAndGoCopy.ConfirmationPaymentCopy payment;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f((confirmationCopy == null || (payment = confirmationCopy.getPayment()) == null) ? null : payment.getGift(), new Function0() { // from class: k60.d4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationPaymentGift_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationPaymentOriginalPrice() {
        ScanAndGoCopy.ConfirmationPaymentCopy payment;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f((confirmationCopy == null || (payment = confirmationCopy.getPayment()) == null) ? null : payment.getOriginalPrice(), new Function0() { // from class: k60.k5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationPaymentOriginalPrice_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationPaymentPrices() {
        ScanAndGoCopy.ConfirmationPaymentCopy payment;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f((confirmationCopy == null || (payment = confirmationCopy.getPayment()) == null) ? null : payment.getPrices(), new Function0() { // from class: k60.i1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationPaymentPrices_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationPaymentReward() {
        ScanAndGoCopy.ConfirmationPaymentCopy payment;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f((confirmationCopy == null || (payment = confirmationCopy.getPayment()) == null) ? null : payment.getReward(), new Function0() { // from class: k60.g0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationPaymentReward_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationPaymentSubTotal() {
        ScanAndGoCopy.ConfirmationPaymentCopy payment;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f((confirmationCopy == null || (payment = confirmationCopy.getPayment()) == null) ? null : payment.getSubTotal(), new Function0() { // from class: k60.c3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationPaymentSubTotal_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationPaymentTax() {
        ScanAndGoCopy.ConfirmationPaymentCopy payment;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f((confirmationCopy == null || (payment = confirmationCopy.getPayment()) == null) ? null : payment.getTax(), new Function0() { // from class: k60.v3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationPaymentTax_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationPaymentTitle() {
        ScanAndGoCopy.ConfirmationPaymentCopy payment;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f((confirmationCopy == null || (payment = confirmationCopy.getPayment()) == null) ? null : payment.getTitle(), new Function0() { // from class: k60.o
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationPaymentTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationPaymentTotalDiscount() {
        ScanAndGoCopy.ConfirmationPaymentCopy payment;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f((confirmationCopy == null || (payment = confirmationCopy.getPayment()) == null) ? null : payment.getTotalDiscount(), new Function0() { // from class: k60.t3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationPaymentTotalDiscount_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationPaymentTotalPaymentDue() {
        ScanAndGoCopy.ConfirmationPaymentCopy payment;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f((confirmationCopy == null || (payment = confirmationCopy.getPayment()) == null) ? null : payment.getTotalPaymentDue(), new Function0() { // from class: k60.m1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationPaymentTotalPaymentDue_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationPurchasedDescription() {
        ScanAndGoCopy.ConfirmationDescriptionCopy description;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f((confirmationCopy == null || (description = confirmationCopy.getDescription()) == null) ? null : description.getPurchased(), new Function0() { // from class: k60.e0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationPurchasedDescription_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationTotalItemsDescription() {
        ScanAndGoCopy.ConfirmationDescriptionCopy description;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f((confirmationCopy == null || (description = confirmationCopy.getDescription()) == null) ? null : description.getTotalItems(), new Function0() { // from class: k60.g4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationTotalItemsDescription_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getConfirmationTotalPriceDescription() {
        ScanAndGoCopy.ConfirmationDescriptionCopy description;
        ScanAndGoCopy.ConfirmationScreenCopy confirmationCopy = getConfirmationCopy();
        return y.f((confirmationCopy == null || (description = confirmationCopy.getDescription()) == null) ? null : description.getTotalPrice(), new Function0() { // from class: k60.f2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_confirmationTotalPriceDescription_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getDialogConfirmationRemoveAccessibilityDismissButton() {
        return getBagDialogConfirmationRemoveItemTitle() + ". " + getString(R.string.scanngo_accessibility_role_dialog) + " " + getString(R.string.scanngo_accessibility_dismiss_button);
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getFlashLightDetailError() {
        ScanAndGoCopy.ScannerErrors.FlashScannerError flash;
        ScanAndGoCopy.ScannerErrors scannerErrors = getScannerErrors();
        return y.f((scannerErrors == null || (flash = scannerErrors.getFlash()) == null) ? null : flash.getBannerDetail(), new Function0() { // from class: k60.n1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_flashLightDetailError_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getFlashLightTitleError() {
        ScanAndGoCopy.ScannerErrors.FlashScannerError flash;
        ScanAndGoCopy.ScannerErrors scannerErrors = getScannerErrors();
        return y.f((scannerErrors == null || (flash = scannerErrors.getFlash()) == null) ? null : flash.getBannerTitle(), new Function0() { // from class: k60.j2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_flashLightTitleError_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getLocationValidatorLocationServiceOffCancelCta() {
        ScanAndGoCopy.LocationServicesOffCopy locationServicesOff;
        ScanAndGoCopy.LocationValidatorCopy locationValidatorCopy = getLocationValidatorCopy();
        return y.f((locationValidatorCopy == null || (locationServicesOff = locationValidatorCopy.getLocationServicesOff()) == null) ? null : locationServicesOff.getCancelCta(), new Function0() { // from class: k60.p4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_locationValidatorLocationServiceOffCancelCta_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getLocationValidatorLocationServiceOffCta() {
        ScanAndGoCopy.LocationServicesOffCopy locationServicesOff;
        ScanAndGoCopy.LocationValidatorCopy locationValidatorCopy = getLocationValidatorCopy();
        return y.f((locationValidatorCopy == null || (locationServicesOff = locationValidatorCopy.getLocationServicesOff()) == null) ? null : locationServicesOff.getCta(), new Function0() { // from class: k60.e3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_locationValidatorLocationServiceOffCta_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getLocationValidatorLocationServiceOffDetail() {
        ScanAndGoCopy.LocationServicesOffCopy locationServicesOff;
        ScanAndGoCopy.LocationValidatorCopy locationValidatorCopy = getLocationValidatorCopy();
        return y.f((locationValidatorCopy == null || (locationServicesOff = locationValidatorCopy.getLocationServicesOff()) == null) ? null : locationServicesOff.getDetail(), new Function0() { // from class: k60.q0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_locationValidatorLocationServiceOffDetail_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getLocationValidatorLocationServiceOffNavTitle() {
        ScanAndGoCopy.LocationServicesOffCopy locationServicesOff;
        ScanAndGoCopy.LocationValidatorCopy locationValidatorCopy = getLocationValidatorCopy();
        return y.f((locationValidatorCopy == null || (locationServicesOff = locationValidatorCopy.getLocationServicesOff()) == null) ? null : locationServicesOff.getNavigationTitle(), new Function0() { // from class: k60.i4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_locationValidatorLocationServiceOffNavTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getLocationValidatorLocationServiceOffSettingsCta() {
        ScanAndGoCopy.LocationServicesOffCopy locationServicesOff;
        ScanAndGoCopy.LocationValidatorCopy locationValidatorCopy = getLocationValidatorCopy();
        return y.f((locationValidatorCopy == null || (locationServicesOff = locationValidatorCopy.getLocationServicesOff()) == null) ? null : locationServicesOff.getSettingsCta(), new Function0() { // from class: k60.t0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_locationValidatorLocationServiceOffSettingsCta_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getLocationValidatorLocationServiceOffTitle() {
        ScanAndGoCopy.LocationServicesOffCopy locationServicesOff;
        ScanAndGoCopy.LocationValidatorCopy locationValidatorCopy = getLocationValidatorCopy();
        return y.f((locationValidatorCopy == null || (locationServicesOff = locationValidatorCopy.getLocationServicesOff()) == null) ? null : locationServicesOff.getTitle(), new Function0() { // from class: k60.a1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_locationValidatorLocationServiceOffTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getLocationValidatorLocationServicesNotInRangeCta() {
        ScanAndGoCopy.LocationServicesNotInRangeCopy locationServicesNotInRange;
        ScanAndGoCopy.LocationValidatorCopy locationValidatorCopy = getLocationValidatorCopy();
        return y.f((locationValidatorCopy == null || (locationServicesNotInRange = locationValidatorCopy.getLocationServicesNotInRange()) == null) ? null : locationServicesNotInRange.getCta(), new Function0() { // from class: k60.d3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_locationValidatorLocationServicesNotInRangeCta_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getLocationValidatorLocationServicesNotInRangeDefaultStore() {
        ScanAndGoCopy.LocationServicesNotInRangeCopy locationServicesNotInRange;
        ScanAndGoCopy.LocationValidatorCopy locationValidatorCopy = getLocationValidatorCopy();
        return y.f((locationValidatorCopy == null || (locationServicesNotInRange = locationValidatorCopy.getLocationServicesNotInRange()) == null) ? null : locationServicesNotInRange.getDefaultStore(), new Function0() { // from class: k60.u2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_locationValidatorLocationServicesNotInRangeDefaultStore_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getLocationValidatorLocationServicesNotInRangeTitle() {
        ScanAndGoCopy.LocationServicesNotInRangeCopy locationServicesNotInRange;
        ScanAndGoCopy.LocationValidatorCopy locationValidatorCopy = getLocationValidatorCopy();
        return y.f((locationValidatorCopy == null || (locationServicesNotInRange = locationValidatorCopy.getLocationServicesNotInRange()) == null) ? null : locationServicesNotInRange.getTitle(), new Function0() { // from class: k60.l2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_locationValidatorLocationServicesNotInRangeTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getLocationValidatorPreciseLocationOffCta() {
        ScanAndGoCopy.PreciseLocationOffCopy preciseLocationOff;
        ScanAndGoCopy.LocationValidatorCopy locationValidatorCopy = getLocationValidatorCopy();
        return y.f((locationValidatorCopy == null || (preciseLocationOff = locationValidatorCopy.getPreciseLocationOff()) == null) ? null : preciseLocationOff.getCta(), new Function0() { // from class: k60.l6
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_locationValidatorPreciseLocationOffCta_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getLocationValidatorPreciseLocationOffDetail() {
        ScanAndGoCopy.PreciseLocationOffCopy preciseLocationOff;
        ScanAndGoCopy.LocationValidatorCopy locationValidatorCopy = getLocationValidatorCopy();
        return y.f((locationValidatorCopy == null || (preciseLocationOff = locationValidatorCopy.getPreciseLocationOff()) == null) ? null : preciseLocationOff.getDetail(), new Function0() { // from class: k60.b4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_locationValidatorPreciseLocationOffDetail_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getLocationValidatorPreciseLocationOffNavTitle() {
        ScanAndGoCopy.PreciseLocationOffCopy preciseLocationOff;
        ScanAndGoCopy.LocationValidatorCopy locationValidatorCopy = getLocationValidatorCopy();
        return y.f((locationValidatorCopy == null || (preciseLocationOff = locationValidatorCopy.getPreciseLocationOff()) == null) ? null : preciseLocationOff.getNavigationTitle(), new Function0() { // from class: k60.y2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_locationValidatorPreciseLocationOffNavTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getLocationValidatorPreciseLocationOffTitle() {
        ScanAndGoCopy.PreciseLocationOffCopy preciseLocationOff;
        ScanAndGoCopy.LocationValidatorCopy locationValidatorCopy = getLocationValidatorCopy();
        return y.f((locationValidatorCopy == null || (preciseLocationOff = locationValidatorCopy.getPreciseLocationOff()) == null) ? null : preciseLocationOff.getTitle(), new Function0() { // from class: k60.j1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_locationValidatorPreciseLocationOffTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getManualEntryInvalidBarcodeText() {
        ScanAndGoCopy.ManualEntryScreenCopy manualEntry;
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        return y.f((addItemToBagCopy == null || (manualEntry = addItemToBagCopy.getManualEntry()) == null) ? null : manualEntry.getInvalidBarcodeText(), new Function0() { // from class: k60.o3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_manualEntryInvalidBarcodeText_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getMaxQuantityError() {
        ScanAndGoCopy.AddItemErrors addItemErrors;
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        return y.f((addItemToBagCopy == null || (addItemErrors = addItemToBagCopy.getAddItemErrors()) == null) ? null : addItemErrors.getMaxQuantity(), new Function0() { // from class: k60.q
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_maxQuantityError_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getPriceCheckerDialogCameraSettingsDismissCTA() {
        ScanAndGoCopy.ScannerErrors.CameraDisabled cameraDisabled;
        ScanAndGoCopy.ScannerErrors scannerErrors = getScannerErrors();
        return y.f((scannerErrors == null || (cameraDisabled = scannerErrors.getCameraDisabled()) == null) ? null : cameraDisabled.getAlertDismissCTA(), new Function0() { // from class: k60.r4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_priceCheckerDialogCameraSettingsDismissCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getPriceCheckerDialogCameraSettingsSettingsCTA() {
        ScanAndGoCopy.ScannerErrors.CameraDisabled cameraDisabled;
        ScanAndGoCopy.ScannerErrors scannerErrors = getScannerErrors();
        return y.f((scannerErrors == null || (cameraDisabled = scannerErrors.getCameraDisabled()) == null) ? null : cameraDisabled.getAlertSettingsCTA(), new Function0() { // from class: k60.e2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_priceCheckerDialogCameraSettingsSettingsCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getPriceCheckerDialogCameraSettingsTitle() {
        ScanAndGoCopy.ScannerErrors.CameraDisabled cameraDisabled;
        ScanAndGoCopy.ScannerErrors scannerErrors = getScannerErrors();
        return y.f((scannerErrors == null || (cameraDisabled = scannerErrors.getCameraDisabled()) == null) ? null : cameraDisabled.getAlertTitle(), new Function0() { // from class: k60.n5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_priceCheckerDialogCameraSettingsTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getPriceCheckerDialogMMCCTAItemAdded() {
        return getString(R.string.scanngo_pricechecker_item_added);
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getPriceCheckerDialogMMCCloseIcon() {
        return PeptasiaIconsKt.CLOSE_ICON;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getPriceCheckerErrorConnectivity() {
        ScanAndGoCopy.PriceCheckerScreensCopy.PriceCheckItemErrors priceCheckItemErrors;
        ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
        return y.f((priceCheckerCopy == null || (priceCheckItemErrors = priceCheckerCopy.getPriceCheckItemErrors()) == null) ? null : priceCheckItemErrors.getConnectivity(), new Function0() { // from class: k60.n2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_priceCheckerErrorConnectivity_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getPriceCheckerErrorGettingPriceMessage() {
        ScanAndGoCopy.PriceCheckerScreensCopy.PriceCheckItemErrors priceCheckItemErrors;
        ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
        return y.f((priceCheckerCopy == null || (priceCheckItemErrors = priceCheckerCopy.getPriceCheckItemErrors()) == null) ? null : priceCheckItemErrors.getBarcodeNotFound(), new Function0() { // from class: k60.c1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_priceCheckerErrorGettingPriceMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getPriceCheckerErrorGettingPriceTitle() {
        ScanAndGoCopy.PriceCheckerScreensCopy.ErrorBanner errorBanner;
        ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
        return y.f((priceCheckerCopy == null || (errorBanner = priceCheckerCopy.getErrorBanner()) == null) ? null : errorBanner.getTitle(), new Function0() { // from class: k60.b
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_priceCheckerErrorGettingPriceTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getPriceCheckerErrorGettingSettings() {
        ScanAndGoCopy.PriceCheckerScreensCopy.ErrorBanner errorBanner;
        ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
        return y.f((priceCheckerCopy == null || (errorBanner = priceCheckerCopy.getErrorBanner()) == null) ? null : errorBanner.getDetail(), new Function0() { // from class: k60.j4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_priceCheckerErrorGettingSettings_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getPriceCheckerFeatureDisabledScreenCopy() {
        ScanAndGoCopy.PriceCheckerScreensCopy.FeatureDisabled featureDisabled;
        ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
        return y.f((priceCheckerCopy == null || (featureDisabled = priceCheckerCopy.getFeatureDisabled()) == null) ? null : featureDisabled.getDetail(), new Function0() { // from class: k60.z1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_priceCheckerFeatureDisabledScreenCopy_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getPriceCheckerFeatureDisabledScreenCta() {
        ScanAndGoCopy.PriceCheckerScreensCopy.FeatureDisabled featureDisabled;
        ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
        return y.f((priceCheckerCopy == null || (featureDisabled = priceCheckerCopy.getFeatureDisabled()) == null) ? null : featureDisabled.getCta(), new Function0() { // from class: k60.h0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_priceCheckerFeatureDisabledScreenCta_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getPriceCheckerFeatureDisabledScreenHeader() {
        ScanAndGoCopy.PriceCheckerScreensCopy.FeatureDisabled featureDisabled;
        ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
        return y.f((priceCheckerCopy == null || (featureDisabled = priceCheckerCopy.getFeatureDisabled()) == null) ? null : featureDisabled.getMainTitle(), new Function0() { // from class: k60.y0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_priceCheckerFeatureDisabledScreenHeader_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getPriceCheckerFeatureDisabledScreenTitle() {
        ScanAndGoCopy.PriceCheckerScreensCopy.FeatureDisabled featureDisabled;
        ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
        return y.f((priceCheckerCopy == null || (featureDisabled = priceCheckerCopy.getFeatureDisabled()) == null) ? null : featureDisabled.getTitle(), new Function0() { // from class: k60.m
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_priceCheckerFeatureDisabledScreenTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getProductToastCta(boolean isPriceChecker) {
        return isPriceChecker ? getPriceCheckerDialogMMCCTA() : getToastAddItemCta();
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getProductToastDisclaimerText(boolean isPriceChecker) {
        return isPriceChecker ? getPriceCheckerDialogMMCDisclaimer() : getToastAddItemDisclaimerText();
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @Nullable
    public String getProductToastMMCDescription(boolean isPriceChecker) {
        if (isPriceChecker) {
            return getPriceCheckerDialogMMCDescription();
        }
        return null;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @Nullable
    public String getProductToastMMCIcon(boolean isPriceChecker) {
        if (isPriceChecker) {
            return getPriceCheckerDialogMMCIcon();
        }
        return null;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getPurchaseHistoryEmptyMessage() {
        ScanAndGoCopy.PurchaseHistoryEmpty empty;
        ScanAndGoCopy.PurchaseHistory purchaseHistory = getPurchaseHistory();
        return y.f((purchaseHistory == null || (empty = purchaseHistory.getEmpty()) == null) ? null : empty.getMessage(), new Function0() { // from class: k60.a
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_purchaseHistoryEmptyMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getPurchaseHistoryEmptyTitle() {
        ScanAndGoCopy.PurchaseHistoryEmpty empty;
        ScanAndGoCopy.PurchaseHistory purchaseHistory = getPurchaseHistory();
        return y.f((purchaseHistory == null || (empty = purchaseHistory.getEmpty()) == null) ? null : empty.getTitle(), new Function0() { // from class: k60.p1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_purchaseHistoryEmptyTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @Nullable
    public String getPurchaseHistoryFooterMessage() {
        ScanAndGoCopy.PurchaseHistory purchaseHistory = getPurchaseHistory();
        if (purchaseHistory != null) {
            return purchaseHistory.getFooterMessage();
        }
        return null;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getPurchaseHistoryHeader() {
        ScanAndGoCopy.PurchaseHistory purchaseHistory = getPurchaseHistory();
        return y.f(purchaseHistory != null ? purchaseHistory.getHeader() : null, new Function0() { // from class: k60.w1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_purchaseHistoryHeader_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getPurchaseHistoryViewDetailsCta() {
        ScanAndGoCopy.PurchaseHistory purchaseHistory = getPurchaseHistory();
        return y.f(purchaseHistory != null ? purchaseHistory.getViewDetailsCta() : null, new Function0() { // from class: k60.s1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_purchaseHistoryViewDetailsCta_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getScannerCameraDetailError() {
        ScanAndGoCopy.ScannerErrors.FlashScannerError scanner;
        ScanAndGoCopy.ScannerErrors scannerErrors = getScannerErrors();
        return y.f((scannerErrors == null || (scanner = scannerErrors.getScanner()) == null) ? null : scanner.getBannerDetail(), new Function0() { // from class: k60.k4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_scannerCameraDetailError_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getScannerCameraTitleError() {
        ScanAndGoCopy.ScannerErrors.FlashScannerError scanner;
        ScanAndGoCopy.ScannerErrors scannerErrors = getScannerErrors();
        return y.f((scannerErrors == null || (scanner = scannerErrors.getScanner()) == null) ? null : scanner.getBannerTitle(), new Function0() { // from class: k60.v1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_scannerCameraTitleError_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListPurchaseHistoryCta() {
        ScanAndGoCopy.StoreSelection storeSelection = getStoreSelection();
        return y.f(storeSelection != null ? storeSelection.getSecondaryText() : null, new Function0() { // from class: k60.e4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListPurchaseHistoryCta_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListScreenHeader() {
        ScanAndGoCopy.StoreSelection storeSelection = getStoreSelection();
        return y.f(storeSelection != null ? storeSelection.getTitle() : null, new Function0() { // from class: k60.h
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListScreenHeader_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftCloseIcon() {
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f(storeListUpLiftCopy != null ? storeListUpLiftCopy.getCloseIcon() : null, new Function0() { // from class: k60.u0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftCloseIcon_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftCollapseLocationsIcon() {
        ScanAndGoCopy.StoreListUpLiftExpandCollapseLocations expandCollapseLocations;
        ScanAndGoCopy.StoreListUpLiftExpandCollapseItem collapse;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (expandCollapseLocations = storeListUpLiftCopy.getExpandCollapseLocations()) == null || (collapse = expandCollapseLocations.getCollapse()) == null) ? null : collapse.getIcon(), new Function0() { // from class: k60.a2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftCollapseLocationsIcon_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftCollapseLocationsTitle() {
        ScanAndGoCopy.StoreListUpLiftExpandCollapseLocations expandCollapseLocations;
        ScanAndGoCopy.StoreListUpLiftExpandCollapseItem collapse;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (expandCollapseLocations = storeListUpLiftCopy.getExpandCollapseLocations()) == null || (collapse = expandCollapseLocations.getCollapse()) == null) ? null : collapse.getTitle(), new Function0() { // from class: k60.m6
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftCollapseLocationsTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftErrorCta() {
        ScanAndGoCopy.StoreListUpLiftError error;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (error = storeListUpLiftCopy.getError()) == null) ? null : error.getCta(), new Function0() { // from class: k60.j6
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftErrorCta_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftErrorMessage() {
        ScanAndGoCopy.StoreListUpLiftError error;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (error = storeListUpLiftCopy.getError()) == null) ? null : error.getMessage(), new Function0() { // from class: k60.u
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftErrorMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftErrorTitle() {
        ScanAndGoCopy.StoreListUpLiftError error;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (error = storeListUpLiftCopy.getError()) == null) ? null : error.getTitle(), new Function0() { // from class: k60.g1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftErrorTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftExpandLocationsIcon() {
        ScanAndGoCopy.StoreListUpLiftExpandCollapseLocations expandCollapseLocations;
        ScanAndGoCopy.StoreListUpLiftExpandCollapseItem expand;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (expandCollapseLocations = storeListUpLiftCopy.getExpandCollapseLocations()) == null || (expand = expandCollapseLocations.getExpand()) == null) ? null : expand.getIcon(), new Function0() { // from class: k60.s0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftExpandLocationsIcon_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftExpandLocationsTitle() {
        ScanAndGoCopy.StoreListUpLiftExpandCollapseLocations expandCollapseLocations;
        ScanAndGoCopy.StoreListUpLiftExpandCollapseItem expand;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (expandCollapseLocations = storeListUpLiftCopy.getExpandCollapseLocations()) == null || (expand = expandCollapseLocations.getExpand()) == null) ? null : expand.getTitle(), new Function0() { // from class: k60.i5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftExpandLocationsTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftNeedHelpLearnMoreIcon() {
        ScanAndGoCopy.StoreListUpLiftNeedHelp needHelp;
        List<ScanAndGoCopy.StoreListUpLiftNeedHelpItem> items;
        ScanAndGoCopy.StoreListUpLiftNeedHelpItem storeListUpLiftNeedHelpItem;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (needHelp = storeListUpLiftCopy.getNeedHelp()) == null || (items = needHelp.getItems()) == null || (storeListUpLiftNeedHelpItem = (ScanAndGoCopy.StoreListUpLiftNeedHelpItem) CollectionsKt.getOrNull(items, 2)) == null) ? null : storeListUpLiftNeedHelpItem.getIcon(), new Function0() { // from class: k60.c6
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftNeedHelpLearnMoreIcon_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftNeedHelpLearnMoreLabel() {
        ScanAndGoCopy.StoreListUpLiftNeedHelp needHelp;
        List<ScanAndGoCopy.StoreListUpLiftNeedHelpItem> items;
        ScanAndGoCopy.StoreListUpLiftNeedHelpItem storeListUpLiftNeedHelpItem;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (needHelp = storeListUpLiftCopy.getNeedHelp()) == null || (items = needHelp.getItems()) == null || (storeListUpLiftNeedHelpItem = (ScanAndGoCopy.StoreListUpLiftNeedHelpItem) CollectionsKt.getOrNull(items, 2)) == null) ? null : storeListUpLiftNeedHelpItem.getLabel(), new Function0() { // from class: k60.y
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftNeedHelpLearnMoreLabel_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftNeedHelpPurchaseHistoryIcon() {
        ScanAndGoCopy.StoreListUpLiftNeedHelp needHelp;
        List<ScanAndGoCopy.StoreListUpLiftNeedHelpItem> items;
        ScanAndGoCopy.StoreListUpLiftNeedHelpItem storeListUpLiftNeedHelpItem;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (needHelp = storeListUpLiftCopy.getNeedHelp()) == null || (items = needHelp.getItems()) == null || (storeListUpLiftNeedHelpItem = (ScanAndGoCopy.StoreListUpLiftNeedHelpItem) CollectionsKt.firstOrNull(items)) == null) ? null : storeListUpLiftNeedHelpItem.getIcon(), new Function0() { // from class: k60.d
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftNeedHelpPurchaseHistoryIcon_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftNeedHelpPurchaseHistoryLabel() {
        ScanAndGoCopy.StoreListUpLiftNeedHelp needHelp;
        List<ScanAndGoCopy.StoreListUpLiftNeedHelpItem> items;
        ScanAndGoCopy.StoreListUpLiftNeedHelpItem storeListUpLiftNeedHelpItem;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (needHelp = storeListUpLiftCopy.getNeedHelp()) == null || (items = needHelp.getItems()) == null || (storeListUpLiftNeedHelpItem = (ScanAndGoCopy.StoreListUpLiftNeedHelpItem) CollectionsKt.firstOrNull(items)) == null) ? null : storeListUpLiftNeedHelpItem.getLabel(), new Function0() { // from class: k60.y5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftNeedHelpPurchaseHistoryLabel_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftNeedHelpTitle() {
        ScanAndGoCopy.StoreListUpLiftNeedHelp needHelp;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (needHelp = storeListUpLiftCopy.getNeedHelp()) == null) ? null : needHelp.getTitle(), new Function0() { // from class: k60.o4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftNeedHelpTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftNeedHelpTutorialIcon() {
        ScanAndGoCopy.StoreListUpLiftNeedHelp needHelp;
        List<ScanAndGoCopy.StoreListUpLiftNeedHelpItem> items;
        ScanAndGoCopy.StoreListUpLiftNeedHelpItem storeListUpLiftNeedHelpItem;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (needHelp = storeListUpLiftCopy.getNeedHelp()) == null || (items = needHelp.getItems()) == null || (storeListUpLiftNeedHelpItem = (ScanAndGoCopy.StoreListUpLiftNeedHelpItem) CollectionsKt.getOrNull(items, 1)) == null) ? null : storeListUpLiftNeedHelpItem.getIcon(), new Function0() { // from class: k60.t4
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftNeedHelpTutorialIcon_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftNeedHelpTutorialLabel() {
        ScanAndGoCopy.StoreListUpLiftNeedHelp needHelp;
        List<ScanAndGoCopy.StoreListUpLiftNeedHelpItem> items;
        ScanAndGoCopy.StoreListUpLiftNeedHelpItem storeListUpLiftNeedHelpItem;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (needHelp = storeListUpLiftCopy.getNeedHelp()) == null || (items = needHelp.getItems()) == null || (storeListUpLiftNeedHelpItem = (ScanAndGoCopy.StoreListUpLiftNeedHelpItem) CollectionsKt.getOrNull(items, 1)) == null) ? null : storeListUpLiftNeedHelpItem.getLabel(), new Function0() { // from class: k60.p3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftNeedHelpTutorialLabel_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftOtherParticipantStoresTitle() {
        ScanAndGoCopy.StoreListUpLiftParticipantStores participantStores;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (participantStores = storeListUpLiftCopy.getParticipantStores()) == null) ? null : participantStores.getTitleOtherParticipant(), new Function0() { // from class: k60.v0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftOtherParticipantStoresTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftParticipantStoresDescription() {
        ScanAndGoCopy.StoreListUpLiftParticipantStores participantStores;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (participantStores = storeListUpLiftCopy.getParticipantStores()) == null) ? null : participantStores.getDescription(), new Function0() { // from class: k60.g6
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftParticipantStoresDescription_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftParticipantStoresTitle() {
        ScanAndGoCopy.StoreListUpLiftParticipantStores participantStores;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (participantStores = storeListUpLiftCopy.getParticipantStores()) == null) ? null : participantStores.getTitleParticipant(), new Function0() { // from class: k60.c2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftParticipantStoresTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftSavedItemsDialogMessage() {
        ScanAndGoCopy.StoreListUpLiftSavedItemsDialog savedItemsDialog;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (savedItemsDialog = storeListUpLiftCopy.getSavedItemsDialog()) == null) ? null : savedItemsDialog.getMessage(), new Function0() { // from class: k60.i
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftSavedItemsDialogMessage_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftSavedItemsDialogNoCTA() {
        ScanAndGoCopy.StoreListUpLiftSavedItemsDialog savedItemsDialog;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (savedItemsDialog = storeListUpLiftCopy.getSavedItemsDialog()) == null) ? null : savedItemsDialog.getNoCTA(), new Function0() { // from class: k60.q1
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftSavedItemsDialogNoCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftSavedItemsDialogTitle() {
        ScanAndGoCopy.StoreListUpLiftSavedItemsDialog savedItemsDialog;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (savedItemsDialog = storeListUpLiftCopy.getSavedItemsDialog()) == null) ? null : savedItemsDialog.getTitle(), new Function0() { // from class: k60.z2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftSavedItemsDialogTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftSavedItemsDialogYesCTA() {
        ScanAndGoCopy.StoreListUpLiftSavedItemsDialog savedItemsDialog;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (savedItemsDialog = storeListUpLiftCopy.getSavedItemsDialog()) == null) ? null : savedItemsDialog.getYesCTA(), new Function0() { // from class: k60.t5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftSavedItemsDialogYesCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftStoreCardOperatingHourLabel(@NotNull final String type) {
        ScanAndGoCopy.StoreListUpLiftStoreCard storeCard;
        Map<String, String> availableHoursTypes;
        Intrinsics.checkNotNullParameter(type, "type");
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (storeCard = storeListUpLiftCopy.getStoreCard()) == null || (availableHoursTypes = storeCard.getAvailableHoursTypes()) == null) ? null : availableHoursTypes.get(type), new Function0() { // from class: k60.t2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.getStoreListUpLiftStoreCardOperatingHourLabel$lambda$0(type);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftStoreCardStartScanningCTA() {
        ScanAndGoCopy.StoreListUpLiftStoreCard storeCard;
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f((storeListUpLiftCopy == null || (storeCard = storeListUpLiftCopy.getStoreCard()) == null) ? null : storeCard.getStartScanningCTA(), new Function0() { // from class: k60.l0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftStoreCardStartScanningCTA_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftTitle() {
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f(storeListUpLiftCopy != null ? storeListUpLiftCopy.getTitle() : null, new Function0() { // from class: k60.l
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftTitle_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getStoreListUpLiftYouAreHereLabel() {
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        return y.f(storeListUpLiftCopy != null ? storeListUpLiftCopy.getYouAreHereTitle() : null, new Function0() { // from class: k60.r5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_storeListUpLiftYouAreHereLabel_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getTitleSectionStoresNearMe() {
        ScanAndGoCopy.StoreSelectionGroups groups;
        ScanAndGoCopy.StoreSelection storeSelection = getStoreSelection();
        return y.f((storeSelection == null || (groups = storeSelection.getGroups()) == null) ? null : groups.getStoresNearMe(), new Function0() { // from class: k60.d6
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_titleSectionStoresNearMe_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getToastAddItemCtaItemAdded() {
        ScanAndGoCopy.AddItemScreensCopy.Toast toast;
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        return y.f((addItemToBagCopy == null || (toast = addItemToBagCopy.getToast()) == null) ? null : toast.getCtaItemAdded(), new Function0() { // from class: k60.m3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl._get_toastAddItemCtaItemAdded_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getToastAddItemIconItemAdded() {
        ScanAndGoCopy.AddItemScreensCopy.Toast toast;
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        return y.f((addItemToBagCopy == null || (toast = addItemToBagCopy.getToast()) == null) ? null : toast.getIconItemAdded(), new Function0() { // from class: k60.z5
            public final Object invoke() {
                return PeptasiaIconsKt.CHECK_ADDED_TO_BAG;
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getTutorialCloseButtonText() {
        return getString(R.string.scanngo_tutorial_close);
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getTutorialDismissButtonText(int step) {
        String secondaryCTA;
        ScanAndGoCopy.TutorialSteps tutorialSteps = (ScanAndGoCopy.TutorialSteps) CollectionsKt.getOrNull(getTutorialSteps(), step);
        if (tutorialSteps == null || (secondaryCTA = tutorialSteps.getSecondaryCTA()) == null) {
            return step == 0 ? getString(R.string.scanngo_tutorial_skip) : getString(R.string.scanngo_tutorial_close);
        }
        return secondaryCTA;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getTutorialPrimaryCta(int step, int totalSteps) {
        String primaryCTA;
        ScanAndGoCopy.TutorialSteps tutorialSteps = (ScanAndGoCopy.TutorialSteps) CollectionsKt.getOrNull(getTutorialSteps(), step);
        if (tutorialSteps == null || (primaryCTA = tutorialSteps.getPrimaryCTA()) == null) {
            return step == totalSteps + (-1) ? getString(R.string.scanngo_tutorial_start_shopping) : getString(R.string.scanngo_tutorial_next);
        }
        return primaryCTA;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String getTutorialPrimaryCtaAccessibility(int step, int totalSteps) {
        String primaryCTAAccessibilityLabel;
        ScanAndGoCopy.TutorialSteps tutorialSteps = (ScanAndGoCopy.TutorialSteps) CollectionsKt.getOrNull(getTutorialSteps(), step);
        if (tutorialSteps == null || (primaryCTAAccessibilityLabel = tutorialSteps.getPrimaryCTAAccessibilityLabel()) == null) {
            return step == totalSteps + (-1) ? getString(R.string.scanngo_tutorial_start_shopping) : getString(R.string.scanngo_tutorial_next);
        }
        return primaryCTAAccessibilityLabel;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @Nullable
    public String getTutorialStepMessage(int step) {
        ScanAndGoCopy.TutorialSteps tutorialSteps = (ScanAndGoCopy.TutorialSteps) CollectionsKt.getOrNull(getTutorialSteps(), step);
        if (tutorialSteps != null) {
            return tutorialSteps.getMessage();
        }
        return null;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String loadingProductDetails(boolean isPriceChecker) {
        ScanAndGoCopy.ScannerScreenCopy scanner;
        if (!isPriceChecker) {
            return getString(R.string.loading);
        }
        ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
        return y.f((priceCheckerCopy == null || (scanner = priceCheckerCopy.getScanner()) == null) ? null : scanner.getLoaderText(), new Function0() { // from class: k60.u3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.loadingProductDetails$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String locationValidatorLocationServicesNotInRangeDetail(@NotNull String storeName) {
        final String str;
        String strReplace$default;
        ScanAndGoCopy.LocationServicesNotInRangeCopy locationServicesNotInRange;
        String detail;
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        ScanAndGoCopy.LocationValidatorCopy locationValidatorCopy = getLocationValidatorCopy();
        if (locationValidatorCopy == null || (locationServicesNotInRange = locationValidatorCopy.getLocationServicesNotInRange()) == null || (detail = locationServicesNotInRange.getDetail()) == null) {
            str = storeName;
            strReplace$default = null;
        } else {
            str = storeName;
            strReplace$default = StringsKt.replace$default(detail, REPLACE_STORE_NAME_COPY, str, false, 4, (Object) null);
        }
        return y.f(strReplace$default, new Function0() { // from class: k60.c0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.locationValidatorLocationServicesNotInRangeDetail$lambda$0(this.a, str);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String placeholderManualEnterCode(boolean isPriceChecker) {
        ScanAndGoCopy.ManualEntryScreenCopy manualEntry;
        ScanAndGoCopy.ManualEntryScreenCopy manualEntry2;
        String textFieldPlaceholder = null;
        if (isPriceChecker) {
            ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
            if (priceCheckerCopy != null && (manualEntry2 = priceCheckerCopy.getManualEntry()) != null) {
                textFieldPlaceholder = manualEntry2.getTextFieldPlaceholder();
            }
            return y.f(textFieldPlaceholder, new Function0() { // from class: k60.j
                public final Object invoke() {
                    return ScanAndGoCopyProviderImpl.placeholderManualEnterCode$lambda$0(this.a);
                }
            });
        }
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        if (addItemToBagCopy != null && (manualEntry = addItemToBagCopy.getManualEntry()) != null) {
            textFieldPlaceholder = manualEntry.getTextFieldPlaceholder();
        }
        return y.f(textFieldPlaceholder, new Function0() { // from class: k60.k
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.placeholderManualEnterCode$lambda$1(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String priceCheckerDialogCameraSettingsMessage(@NotNull final String env) {
        ScanAndGoCopy.ScannerErrors.CameraDisabled cameraDisabled;
        Intrinsics.checkNotNullParameter(env, "env");
        ScanAndGoCopy.ScannerErrors scannerErrors = getScannerErrors();
        return y.f((scannerErrors == null || (cameraDisabled = scannerErrors.getCameraDisabled()) == null) ? null : cameraDisabled.getAlertDetail(), new Function0() { // from class: k60.j0
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.priceCheckerDialogCameraSettingsMessage$lambda$0(this.a, env);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String scanBarcodeManualEnterCode(boolean isPriceChecker) {
        ScanAndGoCopy.ManualEntryScreenCopy manualEntry;
        ScanAndGoCopy.ManualEntryScreenCopy manualEntry2;
        String scanBarcodeCTA = null;
        if (isPriceChecker) {
            ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
            if (priceCheckerCopy != null && (manualEntry2 = priceCheckerCopy.getManualEntry()) != null) {
                scanBarcodeCTA = manualEntry2.getScanBarcodeCTA();
            }
            return y.f(scanBarcodeCTA, new Function0() { // from class: k60.k2
                public final Object invoke() {
                    return ScanAndGoCopyProviderImpl.scanBarcodeManualEnterCode$lambda$0(this.a);
                }
            });
        }
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        if (addItemToBagCopy != null && (manualEntry = addItemToBagCopy.getManualEntry()) != null) {
            scanBarcodeCTA = manualEntry.getScanBarcodeCTA();
        }
        return y.f(scanBarcodeCTA, new Function0() { // from class: k60.v2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.scanBarcodeManualEnterCode$lambda$1(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @Nullable
    public String storeListUpLiftStoreCardOperatingHourLine(@Nullable String label, @Nullable String start, @Nullable String end) {
        ScanAndGoCopy.StoreListUpLiftStoreCard storeCard;
        String availableHoursLine = null;
        if (start == null || start.length() == 0 || end == null || end.length() == 0) {
            return null;
        }
        ScanAndGoCopy.StoreListUpLiftCopy storeListUpLiftCopy = getStoreListUpLiftCopy();
        if (storeListUpLiftCopy != null && (storeCard = storeListUpLiftCopy.getStoreCard()) != null) {
            availableHoursLine = storeCard.getAvailableHoursLine();
        }
        String str = availableHoursLine;
        if (str == null || StringsKt.isBlank(str)) {
            return this.context.getString(R.string.scanngo_store_list_uplift_operating_hour_line, label, start, end);
        }
        if (label == null) {
            label = "";
        }
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str, REPLACE_TYPE_COPY, label, false, 4, (Object) null), REPLACE_START_TIME_COPY, start, false, 4, (Object) null), REPLACE_END_TIME_COPY, end, false, 4, (Object) null);
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String submitCTAManualEnterCode(boolean isPriceChecker) {
        ScanAndGoCopy.ManualEntryScreenCopy manualEntry;
        ScanAndGoCopy.ManualEntryScreenCopy manualEntry2;
        String submitCTA = null;
        if (isPriceChecker) {
            ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
            if (priceCheckerCopy != null && (manualEntry2 = priceCheckerCopy.getManualEntry()) != null) {
                submitCTA = manualEntry2.getSubmitCTA();
            }
            return y.f(submitCTA, new Function0() { // from class: k60.f3
                public final Object invoke() {
                    return ScanAndGoCopyProviderImpl.submitCTAManualEnterCode$lambda$0(this.a);
                }
            });
        }
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        if (addItemToBagCopy != null && (manualEntry = addItemToBagCopy.getManualEntry()) != null) {
            submitCTA = manualEntry.getSubmitCTA();
        }
        return y.f(submitCTA, new Function0() { // from class: k60.q3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.submitCTAManualEnterCode$lambda$1(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String textManualEnterCode(boolean isPriceChecker) {
        ScanAndGoCopy.ManualEntryScreenCopy manualEntry;
        ScanAndGoCopy.ManualEntryScreenCopy manualEntry2;
        String mainText = null;
        if (isPriceChecker) {
            ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
            if (priceCheckerCopy != null && (manualEntry2 = priceCheckerCopy.getManualEntry()) != null) {
                mainText = manualEntry2.getMainText();
            }
            return y.f(mainText, new Function0() { // from class: k60.h3
                public final Object invoke() {
                    return ScanAndGoCopyProviderImpl.textManualEnterCode$lambda$0(this.a);
                }
            });
        }
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        if (addItemToBagCopy != null && (manualEntry = addItemToBagCopy.getManualEntry()) != null) {
            mainText = manualEntry.getMainText();
        }
        return y.f(mainText, new Function0() { // from class: k60.i3
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.textManualEnterCode$lambda$1(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String titleManualEnterCode(boolean isPriceChecker) {
        ScanAndGoCopy.ManualEntryScreenCopy manualEntry;
        ScanAndGoCopy.ManualEntryScreenCopy manualEntry2;
        String mainTitle = null;
        if (isPriceChecker) {
            ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
            if (priceCheckerCopy != null && (manualEntry2 = priceCheckerCopy.getManualEntry()) != null) {
                mainTitle = manualEntry2.getMainTitle();
            }
            return y.f(mainTitle, new Function0() { // from class: k60.f
                public final Object invoke() {
                    return ScanAndGoCopyProviderImpl.titleManualEnterCode$lambda$0(this.a);
                }
            });
        }
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        if (addItemToBagCopy != null && (manualEntry = addItemToBagCopy.getManualEntry()) != null) {
            mainTitle = manualEntry.getMainTitle();
        }
        return y.f(mainTitle, new Function0() { // from class: k60.g
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.titleManualEnterCode$lambda$1(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String titleScanner(boolean isPriceChecker) {
        ScanAndGoCopy.ScannerScreenCopy scanner;
        ScanAndGoCopy.ScannerScreenCopy scanner2;
        String mainTitle = null;
        if (isPriceChecker) {
            ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
            if (priceCheckerCopy != null && (scanner2 = priceCheckerCopy.getScanner()) != null) {
                mainTitle = scanner2.getMainTitle();
            }
            return y.f(mainTitle, new Function0() { // from class: k60.r2
                public final Object invoke() {
                    return ScanAndGoCopyProviderImpl.titleScanner$lambda$0(this.a);
                }
            });
        }
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        if (addItemToBagCopy != null && (scanner = addItemToBagCopy.getScanner()) != null) {
            mainTitle = scanner.getMainTitle();
        }
        return y.f(mainTitle, new Function0() { // from class: k60.s2
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.titleScanner$lambda$1(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String tutorialAnalyticsLinkType(@NotNull String nextButtonText) {
        Intrinsics.checkNotNullParameter(nextButtonText, "nextButtonText");
        String string = this.context.getString(R.string.scanngo_tutorial_analytics_link_type_format, nextButtonText);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String tutorialAnalyticsPageDetailName(@NotNull String step) {
        Intrinsics.checkNotNullParameter(step, "step");
        String string = this.context.getString(R.string.scanngo_tutorial_analytics_page_detail_name_format, step);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String tutorialAnalyticsStep(int step) {
        String string = this.context.getString(R.string.scanngo_tutorial_analytics_step_format, Integer.valueOf(step));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String tutorialAssetId(int resId) {
        Context context = this.context;
        String string = context.getString(R.string.scanngo_tutorial_analytics_asset_id_format, context.getResources().getResourceEntryName(resId));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String tutorialDismissDescription(@NotNull String copy) {
        Intrinsics.checkNotNullParameter(copy, "copy");
        String string = this.context.getString(R.string.scanngo_accessibility_tutorial_dismiss_button, copy);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String tutorialLottieAnimationDescription(int step) {
        String str = this.context.getResources().getStringArray(R.array.scanngo_accessibility_tutorial_lottie_animation_description)[step];
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        return str;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public List<String> tutorialMessages() {
        String[] stringArray = this.context.getResources().getStringArray(R.array.tutorial_steps_copy);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return ArraysKt.asList(stringArray);
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public List<String> tutorialMessagesAccessibility() {
        String[] stringArray = this.context.getResources().getStringArray(R.array.scanngo_tutorial_steps_copy_accessibility);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return ArraysKt.asList(stringArray);
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String tutorialStepDescription(int step, int totalSteps) {
        String string = this.context.getString(R.string.scanngo_accessibility_tutorial_step_text, Integer.valueOf(totalSteps), Integer.valueOf(step + 1), Integer.valueOf(totalSteps));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String tutorialStepText(int step) {
        String title;
        ScanAndGoCopy.TutorialSteps tutorialSteps = (ScanAndGoCopy.TutorialSteps) CollectionsKt.getOrNull(getTutorialSteps(), step);
        if (tutorialSteps != null && (title = tutorialSteps.getTitle()) != null) {
            return title;
        }
        String string = this.context.getString(R.string.scanngo_tutorial_step, Integer.valueOf(step + 1));
        Intrinsics.checkNotNullExpressionValue(string, "run(...)");
        return string;
    }

    @Override // com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider
    @NotNull
    public String typeBarcodeManually(boolean isPriceChecker) {
        ScanAndGoCopy.ScannerScreenCopy scanner;
        ScanAndGoCopy.ScannerScreenCopy scanner2;
        String enterBarcodeCTA = null;
        if (isPriceChecker) {
            ScanAndGoCopy.PriceCheckerScreensCopy priceCheckerCopy = getPriceCheckerCopy();
            if (priceCheckerCopy != null && (scanner2 = priceCheckerCopy.getScanner()) != null) {
                enterBarcodeCTA = scanner2.getEnterBarcodeCTA();
            }
            return y.f(enterBarcodeCTA, new Function0() { // from class: k60.v5
                public final Object invoke() {
                    return ScanAndGoCopyProviderImpl.typeBarcodeManually$lambda$0(this.a);
                }
            });
        }
        ScanAndGoCopy.AddItemScreensCopy addItemToBagCopy = getAddItemToBagCopy();
        if (addItemToBagCopy != null && (scanner = addItemToBagCopy.getScanner()) != null) {
            enterBarcodeCTA = scanner.getEnterBarcodeCTA();
        }
        return y.f(enterBarcodeCTA, new Function0() { // from class: k60.w5
            public final Object invoke() {
                return ScanAndGoCopyProviderImpl.typeBarcodeManually$lambda$1(this.a);
            }
        });
    }
}
