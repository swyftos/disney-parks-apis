package com.disney.wdpro.park.analytics;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0003\bÃ\u0001\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\nR\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\nR\u0014\u0010\u0013\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\nR\u0014\u0010\u0014\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\nR\u0014\u0010\u0015\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\nR\u0014\u0010\u0016\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\nR\u0014\u0010\u0017\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\nR\u0014\u0010\u0018\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\nR\u0014\u0010\u0019\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\nR\u0014\u0010\u001a\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\nR\u0014\u0010\u001b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\nR\u0014\u0010\u001c\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\nR\u0014\u0010\u001d\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\nR\u0014\u0010\u001e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\nR\u0014\u0010\u001f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\nR\u0014\u0010 \u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\nR\u0014\u0010!\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\nR\u0014\u0010\"\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\nR\u0014\u0010#\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\nR\u0014\u0010$\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\nR\u0014\u0010%\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\nR\u0014\u0010&\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\nR\u0014\u0010'\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\nR\u0014\u0010(\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\nR\u0014\u0010)\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010\nR\u0014\u0010*\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\nR\u0014\u0010+\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\nR\u0014\u0010,\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\nR\u0014\u0010-\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010\nR\u0014\u0010.\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010\nR\u0014\u0010/\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010\nR\u0014\u00100\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010\nR\u0014\u00101\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010\nR\u0014\u00102\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b2\u0010\nR\u0014\u00103\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u0010\nR\u0014\u00104\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b4\u0010\nR\u0014\u00105\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u0010\nR\u0014\u00106\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u0010\nR\u0014\u00107\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u0010\nR\u0014\u00108\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b8\u0010\nR\u0014\u00109\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u0010\nR\u0014\u0010:\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u0010\nR\u0014\u0010;\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u0010\nR\u0014\u0010<\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u0010\nR\u0014\u0010=\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b=\u0010\nR\u0014\u0010>\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u0010\nR\u0014\u0010?\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010\nR\u0014\u0010@\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b@\u0010\nR\u0014\u0010A\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bA\u0010\nR\u0014\u0010B\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u0010\nR\u0014\u0010C\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bC\u0010\nR\u0014\u0010D\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010\nR\u0014\u0010E\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u0010\nR\u0014\u0010F\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u0010\nR\u0014\u0010G\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bG\u0010\nR\u0014\u0010H\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u0010\nR\u0014\u0010I\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bI\u0010\nR\u0014\u0010J\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bJ\u0010\nR\u0014\u0010K\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bK\u0010\nR\u0014\u0010L\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bL\u0010\nR\u0014\u0010M\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bM\u0010\nR\u0014\u0010N\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bN\u0010\nR\u0014\u0010O\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bO\u0010\nR\u0014\u0010P\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bP\u0010\nR\u0014\u0010Q\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bQ\u0010\nR\u0014\u0010R\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bR\u0010\nR\u0014\u0010S\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bS\u0010\nR\u0014\u0010T\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bT\u0010\nR\u0014\u0010U\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bU\u0010\nR\u0014\u0010V\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bV\u0010\nR\u0014\u0010W\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bW\u0010\nR\u0014\u0010X\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bX\u0010\nR\u0014\u0010Y\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bY\u0010\nR\u0014\u0010Z\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bZ\u0010\nR\u0014\u0010[\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b[\u0010\nR\u0014\u0010\\\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\\\u0010\nR\u0014\u0010]\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b]\u0010\nR\u0014\u0010^\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b^\u0010\nR\u0014\u0010_\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b_\u0010\nR\u0014\u0010`\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b`\u0010\nR\u0014\u0010a\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\ba\u0010\nR\u0014\u0010b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bb\u0010\nR\u0014\u0010c\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bc\u0010\nR\u0014\u0010d\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bd\u0010\nR\u0014\u0010e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\be\u0010\nR\u0014\u0010f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bf\u0010\nR\u0014\u0010g\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bg\u0010\nR\u0014\u0010h\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bh\u0010\nR\u0014\u0010i\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bi\u0010\nR\u0014\u0010j\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bj\u0010\nR\u0014\u0010k\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bk\u0010\nR\u0014\u0010l\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bl\u0010\nR\u0014\u0010m\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bm\u0010\nR\u0014\u0010n\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bn\u0010\nR\u0014\u0010o\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bo\u0010\nR\u0014\u0010p\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bp\u0010\nR\u0014\u0010q\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bq\u0010\nR\u0014\u0010r\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\br\u0010\nR\u0014\u0010s\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bs\u0010\nR\u0014\u0010t\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bt\u0010\nR\u0014\u0010u\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bu\u0010\nR\u0014\u0010v\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bv\u0010\nR\u0014\u0010w\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bw\u0010\nR\u0014\u0010x\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bx\u0010\nR\u0014\u0010y\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\by\u0010\nR\u0014\u0010z\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bz\u0010\nR\u0014\u0010{\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b{\u0010\nR\u0014\u0010|\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b|\u0010\nR\u0014\u0010}\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b}\u0010\nR\u0014\u0010~\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b~\u0010\nR\u0014\u0010\u007f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u007f\u0010\nR\u0016\u0010\u0080\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010\nR\u0016\u0010\u0081\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\nR\u0016\u0010\u0082\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010\nR\u0016\u0010\u0083\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010\nR\u0016\u0010\u0084\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010\nR\u0016\u0010\u0085\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010\nR\u0016\u0010\u0086\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010\nR\u0016\u0010\u0087\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010\nR\u0016\u0010\u0088\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010\nR\u0016\u0010\u0089\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010\nR\u0016\u0010\u008a\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010\nR\u0016\u0010\u008b\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010\nR\u0016\u0010\u008c\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010\nR\u0016\u0010\u008d\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010\nR\u0016\u0010\u008e\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010\nR\u0016\u0010\u008f\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010\nR\u0016\u0010\u0090\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010\nR\u0016\u0010\u0091\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010\nR\u0016\u0010\u0092\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010\nR\u0016\u0010\u0093\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010\nR\u0016\u0010\u0094\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010\nR\u0016\u0010\u0095\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010\nR\u0016\u0010\u0096\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010\nR\u0016\u0010\u0097\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010\nR\u0016\u0010\u0098\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010\nR\u0016\u0010\u0099\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010\nR\u0016\u0010\u009a\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010\nR\u0016\u0010\u009b\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010\nR\u0016\u0010\u009c\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010\nR\u0016\u0010\u009d\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u009d\u0001\u0010\nR\u0016\u0010\u009e\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u009e\u0001\u0010\nR\u0016\u0010\u009f\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u009f\u0001\u0010\nR\u0016\u0010 \u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b \u0001\u0010\nR\u0016\u0010¡\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¡\u0001\u0010\nR\u0016\u0010¢\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¢\u0001\u0010\nR\u0016\u0010£\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b£\u0001\u0010\nR\u0016\u0010¤\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¤\u0001\u0010\nR\u0016\u0010¥\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¥\u0001\u0010\nR\u0016\u0010¦\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¦\u0001\u0010\nR\u0016\u0010§\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b§\u0001\u0010\nR\u0016\u0010¨\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¨\u0001\u0010\nR\u0016\u0010©\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b©\u0001\u0010\nR\u0016\u0010ª\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\bª\u0001\u0010\nR\u0016\u0010«\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b«\u0001\u0010\nR\u0016\u0010¬\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¬\u0001\u0010\nR\u0016\u0010\u00ad\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u00ad\u0001\u0010\nR\u0016\u0010®\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b®\u0001\u0010\nR\u0016\u0010¯\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¯\u0001\u0010\nR\u0016\u0010°\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b°\u0001\u0010\nR\u0016\u0010±\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b±\u0001\u0010\nR\u0016\u0010²\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b²\u0001\u0010\nR\u0016\u0010³\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b³\u0001\u0010\nR\u0016\u0010´\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b´\u0001\u0010\nR\u0016\u0010µ\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\bµ\u0001\u0010\nR\u0016\u0010¶\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¶\u0001\u0010\nR\u0016\u0010·\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b·\u0001\u0010\nR\u0016\u0010¸\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¸\u0001\u0010\nR\u0016\u0010¹\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¹\u0001\u0010\nR\u0016\u0010º\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\bº\u0001\u0010\nR\u0016\u0010»\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b»\u0001\u0010\nR\u0016\u0010¼\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¼\u0001\u0010\nR\u0016\u0010½\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b½\u0001\u0010\nR\u0016\u0010¾\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¾\u0001\u0010\nR\u0016\u0010¿\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\b¿\u0001\u0010\nR\u0016\u0010À\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\bÀ\u0001\u0010\nR\u0016\u0010Á\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\bÁ\u0001\u0010\nR\u0016\u0010Â\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\bÂ\u0001\u0010\nR\u0016\u0010Ã\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\bÃ\u0001\u0010\nR\u0016\u0010Ä\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\bÄ\u0001\u0010\nR\u0016\u0010Å\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\bÅ\u0001\u0010\nR\u0016\u0010Æ\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\bÆ\u0001\u0010\nR\u0016\u0010Ç\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\bÇ\u0001\u0010\nR\u0016\u0010È\u0001\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0007\n\u0005\bÈ\u0001\u0010\n¨\u0006É\u0001"}, d2 = {"Lcom/disney/wdpro/park/analytics/a;", "", "<init>", "()V", "", "value", "", "a", "(Z)Ljava/lang/String;", "APP_INSTALLATION_ID", "Ljava/lang/String;", "APP_LOCALE", "APP_LOCALE_NR", "ACTION", "ACTION_ANNUAL_PASS_HOLDERS", "ACTION_FEATURED_HAPPENINGS_CLICK", "ACTION_FEATURED_HAPPENINGS_SWIPE", "ACTION_PHOTO_PASS", "ACTION_LINK_PHOTOS", "ACTION_MY_PHOTOS", "ACTION_REDEEM_FAST_PASS", "ACTION_SELECT_MY_PLANS", "ACTION_DINING_RESERVATION_CHECK_IN", "ACTION_TICKETS_AND_PASSES", "ACTION_TILE_VIEW", "ACTION_TODAY", "ACTION_VIEW_ALL", "ACTION_LOB_OFFER", "ACTION_VIDEO", "ACTION_MULTIVIDEO_CLICK", "ACTION_MULTIVIDEO_SWIPE", "ACTION_MODULE_IMPRESSION", "HUB_VIEW_DETAILS", "BRAZE_CONTENT_CARD", "ABOUT_PAGE", "ENTITY_TYPE", "GUEST_SWID", "ANALYTICS_SCREEN_VARIANT", "DSCRIBE_CONTENT_ID", "PRIMARY_BUTTON_ID", "SECONDARY_BUTTON_ID", "ADDITIONAL_CTA", "MY_GENIE_DAY", "WEB_LINK_ACTION", "ON_PROPERTY", "ABOUT_LINK_CATEGORY", "LOGIN_TYPE", "SIGN_IN_LINK_CATEGORY", "ACTION_SIGN_OUT", "DEEP_LINKING_CAMPAIGN", "CAMPAIGN_APP_LAUNCH", "CAMPAIGN", "PAGE_DETAIL_NAME", "ONE_SOURCE_ID", "RECOMMENDER_OFFER", "ACTION_IMPORTANT_MESSAGES", "ACTION_TIPS_AND_INFORMATION", "ACTION_FAQ", "ACTION_PRIVACY_AND_LEGAL", "ACTION_STATIC_MAP_CLICK", "ACTION_MY_LINES", "ACTION_VQ_START", "ACTION_VIEW_DETAILS", "ACTION_PLAY_APP", "ACTION_SHOP_DISNEY", "ACTION_SWGE_VIEW_HUB", "SWGE_HUB", "ACTION_MY_QUEUES", "TRACK_DASHBOARD", "LINK_CATEGORY", "LINK_CATEGORY_DASHBOARD", "LINK_TYPE", "LINK_TYPE_BUTTON", "LINK_TYPE_CONTENT", "LINK_TYPE_IMAGE", "PAGE_DETAILNAME", "VIEW_TYPE", "VIEW_TYPE_DETAIL", "IMAGEORDER", "CONTENT_DASHBOARD", "DASHBOARD_CONTENT_LIST", "HUB_CONTENT_LIST", "LOGGED_IN_STATUS", "GUEST_LOCATION", "IN_PARK", "OFF_PARK", "TILES", "WATERMARKED", "TEMPLATE", "LOB", "LOB_TEMPLATE", "OFFER_POSITION", "SERVICE_RESPONSE", "PERMISSION_STATE", "CONTENT_GLOBALNAVMENU", "NOTIFICATION_COUNT", "ASSET_ID", "MODULE_ID", "EMPTY_STRING", z30.h.UNDEFINED_VERSION_NAME, "DASHBOARD_MODULE_CLICK", "NONE", "UNKNOWN", "MY_PLAN", "PARK_HOURS", "DASHBOARD", "ICON", "LOCATION", "TILE_NAME", "TODAY", "STATUS", "CAMPAIGN_CODE", "VIDEO_FULL_SCREEN_CONTENT", "CURRENT_CHAPTER", "DISMISS_ACTION", "DISMISS_WITH_SWIPE_ACTION", "CLOSED_CAPTION_ACTION", "PRIMARY_BUTTON_ACTION", "SECONDARY_BUTTON_ACTION", "VIDEO_CATEGORY", "SCREEN_VARIANT", "VIDEO_ERROR", "VIDEO_NETWORK_ERROR", "VIDEO_END", "VIDEO_START", "VIDEO_COMPLETION", "VIDEO_BACKWARD", "VIDEO_FORWARD", "VIDEO_PAUSE", "VIDEO_MAX_PROGRESS_EVENT", "VIDEO_VOLUME_UNMUTE", "VIDEO_VOLUME_MUTE", "VIDEO_VOLUME_CHANGE", "VIDEO_CONTENT_BUTTON_TEXT", "VIDEO_CONTENT_BUTTON_TILE_AREA", "VIDEO_LINK_TYPE_TILE_AREA", "VIDEO_DISCOVERY_SOURCE", "ONBOARDING_START_SCREEN_CONTENT", "ONBOARDING_ACTION_START", "ONBOARDING_LINK_CATEGORY", "ONBOARDING_PAGE_DETAILNAME_START", "ONBOARDING_PAGE_DETAILNAME_NOTIFICATIONS", "ONBOARDING_PAGE_DETAILNAME_LOCATION", "ONBOARDING_LOCATION_SCREEN_CONTENT", "ONBOARDING_LOCATION_ENABLE_ACTION", "ONBOARDING_LOCATION_SKIP_ACTION", "ONBOARDING_LOCATION_CUSTOM_PROMPT_OK_CONTENT", "ONBOARDING_LOCATION_CUSTOM_PROMPT_OK_ACTION", "ONBOARDING_BLUETOOTH_SCREEN_CONTENT", "ONBOARDING_PAGE_DETAILNAME_BLUETOOTH", "ONBOARDING_BLUETOOTH_ENABLE_ACTION", "ONBOARDING_BLUETOOTH_CUSTOM_PROMPT_OK_ACTION", "ONBOARDING_BLUETOOTH_CUSTOM_PROMPT_OK_CONTENT", "ONBOARDING_BAIDU_SCREEN_CONTENT", "ONBOARDING_PAGE_DETAILNAME_BAIDU", "ONBOARDING_BAIDU_ENABLE_ACTION", "ONBOARDING_BAIDU_CUSTOM_PROMPT_YES_ACTION", "ONBOARDING_BAIDU_CUSTOM_PROMPT_ALLOW_CONTENT", "ONBOARDING_BAIDU_CUSTOM_PROMPT_NO_ACTION", "ONBOARDING_BAIDU_CUSTOM_PROMPT_DENY_CONTENT", "ONBOARDING_BAIDU_CUSTOM_PROMPT_LEARN_MORE_ACTION", "ONBOARDING_BAIDU_CUSTOM_PROMPT_LEARN_MORE_CONTENT", "MAP_PRIVACY_LINK_CATEGORY", "CONFIRMATION", "BOOKING_DATE", "BOOKING_WINDOW", "RESORT_RESERVATION_ACTION_NAME", "USER_SETTINGS_ACTION", "USER_SETTINGS_LOCATION_INFO", "USER_SETTINGS_BLUETOOTH", "USER_SETTINGS_OPTIN", "USER_SETTINGS_BLUETOOTH_BACKGROUND", "USER_SETTINGS_LOCATION_DEVICE", "USER_SETTINGS_LOCATION_PRECISE", "PERMISSION_ALWAYS", "PERMISSION_WHILE_IN_USE", "PERMISSION_NEVER", "BLUETOOTH_ON", "BLUETOOTH_OFF", "LOCATION_ON", "LOCATION_OFF", "MODULE_CONTEXT", "ANALYTICS_FINDER", "VIEW_TYPE_MAP", "LISTEN_NOW", "DINING", "WALK_UP_ACTION_JOIN_WALK_UP_LIST", "WALK_UP_LINK_CATEGORY", "WALK_UP_STORE_KEY", "WALK_UP_STORE_DINE_WALK_UP", "WALK_UP_LOCATION_KEY", "WALK_UP_SEARCH_WINDOW_KEY", "WALK_UP_SCREEN_VARIANT_SEARCH", "WALK_UP_JOIN", "AFFILIATION", "JOIN_WALK_UP", "RESULTS_KEY", "CTA_ORDER", "MULTI_SINGLE_PASS_BANNER", "CARD_PASSES_CONTAINER", "ORDER_CONFIRMATION", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 0;

    @NotNull
    public static final String ABOUT_LINK_CATEGORY = "About";

    @NotNull
    public static final String ABOUT_PAGE = "Help";

    @NotNull
    public static final String ACTION = "action";

    @NotNull
    public static final String ACTION_ANNUAL_PASS_HOLDERS = "AnnualPassholders";

    @NotNull
    public static final String ACTION_DINING_RESERVATION_CHECK_IN = "MyPlan_DiningResCheckIn";

    @NotNull
    public static final String ACTION_FAQ = "FAQs";

    @NotNull
    public static final String ACTION_FEATURED_HAPPENINGS_CLICK = "FeaturedHappenings.click";

    @NotNull
    public static final String ACTION_FEATURED_HAPPENINGS_SWIPE = "FeaturedHappenings.swipe";

    @NotNull
    public static final String ACTION_IMPORTANT_MESSAGES = "ImportantMessages";

    @NotNull
    public static final String ACTION_LINK_PHOTOS = "LinkPhotos";

    @NotNull
    public static final String ACTION_LOB_OFFER = "LOBOffer";

    @NotNull
    public static final String ACTION_MODULE_IMPRESSION = "ModuleImpression";

    @NotNull
    public static final String ACTION_MULTIVIDEO_CLICK = "ModuleClick";

    @NotNull
    public static final String ACTION_MULTIVIDEO_SWIPE = "VideoModuleSwipe";

    @NotNull
    public static final String ACTION_MY_LINES = "MyLines";

    @NotNull
    public static final String ACTION_MY_PHOTOS = "MyPhotos";

    @NotNull
    public static final String ACTION_MY_QUEUES = "vqMyQueues";

    @NotNull
    public static final String ACTION_PHOTO_PASS = "PhotoPass";

    @NotNull
    public static final String ACTION_PLAY_APP = "PlayApp";

    @NotNull
    public static final String ACTION_PRIVACY_AND_LEGAL = "PrivacyAndLegal";

    @NotNull
    public static final String ACTION_REDEEM_FAST_PASS = "MyPlan_RedeemFastpass";

    @NotNull
    public static final String ACTION_SELECT_MY_PLANS = "MyPlan_SelectMyPlans";

    @NotNull
    public static final String ACTION_SHOP_DISNEY = "ShopDisney";

    @NotNull
    public static final String ACTION_SIGN_OUT = "SignOut";

    @NotNull
    public static final String ACTION_STATIC_MAP_CLICK = "StaticMapClick";

    @NotNull
    public static final String ACTION_SWGE_VIEW_HUB = "swgeViewHub";

    @NotNull
    public static final String ACTION_TICKETS_AND_PASSES = "TicketsAndPasses";

    @NotNull
    public static final String ACTION_TILE_VIEW = "TileView_";

    @NotNull
    public static final String ACTION_TIPS_AND_INFORMATION = "TipsAndInformation";

    @NotNull
    public static final String ACTION_TODAY = "Today";

    @NotNull
    public static final String ACTION_VIDEO = "Video";

    @NotNull
    public static final String ACTION_VIEW_ALL = "ViewAll";

    @NotNull
    public static final String ACTION_VIEW_DETAILS = "ViewDetails";

    @NotNull
    public static final String ACTION_VQ_START = "VirtualQueueStart";

    @NotNull
    public static final String ADDITIONAL_CTA = "AdditionalCTA";

    @NotNull
    public static final String AFFILIATION = "affiliation";

    @NotNull
    public static final String ANALYTICS_FINDER = "Finder";

    @NotNull
    public static final String ANALYTICS_SCREEN_VARIANT = "screen.variant";

    @NotNull
    public static final String APP_INSTALLATION_ID = "app.instance.id";

    @NotNull
    public static final String APP_LOCALE = "applocale";

    @NotNull
    public static final String APP_LOCALE_NR = "appLocale";

    @NotNull
    public static final String ASSET_ID = "assetid";

    @NotNull
    public static final String BLUETOOTH_OFF = "Bluetooth Off";

    @NotNull
    public static final String BLUETOOTH_ON = "Bluetooth On";

    @NotNull
    public static final String BOOKING_DATE = "booking.date";

    @NotNull
    public static final String BOOKING_WINDOW = "booking.window";

    @NotNull
    public static final String BRAZE_CONTENT_CARD = "brazeContentCard";

    @NotNull
    public static final String CAMPAIGN = "Campaign";

    @NotNull
    public static final String CAMPAIGN_APP_LAUNCH = "Campaign App Launch";

    @NotNull
    public static final String CAMPAIGN_CODE = "campaignCode";

    @NotNull
    public static final String CARD_PASSES_CONTAINER = "cardPassesContainer";

    @NotNull
    public static final String CLOSED_CAPTION_ACTION = "ClosedCaptioning";

    @NotNull
    public static final String CONFIRMATION = "confirmation";

    @NotNull
    public static final String CONTENT_DASHBOARD = "content/dashboard";

    @NotNull
    public static final String CONTENT_GLOBALNAVMENU = "content/globalnavmenu";

    @NotNull
    public static final String CTA_ORDER = "ctaOrder";

    @NotNull
    public static final String CURRENT_CHAPTER = "CurrentChapter";

    @NotNull
    public static final String DASHBOARD = "Dashboard";

    @NotNull
    public static final String DASHBOARD_CONTENT_LIST = "s.list1";

    @NotNull
    public static final String DASHBOARD_MODULE_CLICK = "ModuleClick";

    @NotNull
    public static final String DEEP_LINKING_CAMPAIGN = "CMP";

    @NotNull
    public static final String DINING = "Dining";

    @NotNull
    public static final String DISMISS_ACTION = "VideoExit";

    @NotNull
    public static final String DISMISS_WITH_SWIPE_ACTION = "VideoExit_Swipe";

    @NotNull
    public static final String DSCRIBE_CONTENT_ID = "Dscribe";

    @NotNull
    public static final String EMPTY_STRING = "";

    @NotNull
    public static final String ENTITY_TYPE = "entity.type";

    @NotNull
    public static final String GUEST_LOCATION = "guestlocation";

    @NotNull
    public static final String GUEST_SWID = "guest.swid";

    @NotNull
    public static final String HUB_CONTENT_LIST = "s.list1";

    @NotNull
    public static final String HUB_VIEW_DETAILS = "HubViewDetails";

    @NotNull
    public static final String ICON = "Icon";

    @NotNull
    public static final String IMAGEORDER = "imageorder";

    @NotNull
    public static final a INSTANCE = new a();

    @NotNull
    public static final String IN_PARK = "In Park";

    @NotNull
    public static final String JOIN_WALK_UP = "Pin_JoinWalkUpList";

    @NotNull
    public static final String LINK_CATEGORY = "link.category";

    @NotNull
    public static final String LINK_CATEGORY_DASHBOARD = "Dashboard";

    @NotNull
    public static final String LINK_TYPE = "link.type";

    @NotNull
    public static final String LINK_TYPE_BUTTON = "Button";

    @NotNull
    public static final String LINK_TYPE_CONTENT = "Content";

    @NotNull
    public static final String LINK_TYPE_IMAGE = "Image";

    @NotNull
    public static final String LISTEN_NOW = "Pin_ListenNow";

    @NotNull
    public static final String LOB = "lob";

    @NotNull
    public static final String LOB_TEMPLATE = "template";

    @NotNull
    public static final String LOCATION = "location";

    @NotNull
    public static final String LOCATION_OFF = "Location OFF";

    @NotNull
    public static final String LOCATION_ON = "Location ON";

    @NotNull
    public static final String LOGGED_IN_STATUS = "loggedinstatus";

    @NotNull
    public static final String LOGIN_TYPE = "login.type";

    @NotNull
    public static final String MAP_PRIVACY_LINK_CATEGORY = "MapPrivacyService";

    @NotNull
    public static final String MODULE_CONTEXT = "module.context";

    @NotNull
    public static final String MODULE_ID = "contentid";

    @NotNull
    public static final String MULTI_SINGLE_PASS_BANNER = "MultiSinglePassBanner";

    @NotNull
    public static final String MY_GENIE_DAY = "MyGenieDay";

    @NotNull
    public static final String MY_PLAN = "MyPlan";

    @NotNull
    public static final String NONE = "None";

    @NotNull
    public static final String NOTIFICATION_COUNT = "notification.count";

    @NotNull
    public static final String OFFER_POSITION = "offerposition";

    @NotNull
    public static final String OFF_PARK = "Off Park";

    @NotNull
    public static final String ONBOARDING_ACTION_START = "Get Started";

    @NotNull
    public static final String ONBOARDING_BAIDU_CUSTOM_PROMPT_ALLOW_CONTENT = "tools/onboardtutorial/baiducustomprompt/allowbaiduprivacy";

    @NotNull
    public static final String ONBOARDING_BAIDU_CUSTOM_PROMPT_DENY_CONTENT = "tools/onboardtutorial/baiducustomprompt/denybaiduprivacy";

    @NotNull
    public static final String ONBOARDING_BAIDU_CUSTOM_PROMPT_LEARN_MORE_ACTION = "LearnMore";

    @NotNull
    public static final String ONBOARDING_BAIDU_CUSTOM_PROMPT_LEARN_MORE_CONTENT = "tools/onboardtutorial/baiducustomprompt/baiduprivacy";

    @NotNull
    public static final String ONBOARDING_BAIDU_CUSTOM_PROMPT_NO_ACTION = "No";

    @NotNull
    public static final String ONBOARDING_BAIDU_CUSTOM_PROMPT_YES_ACTION = "Yes";

    @NotNull
    public static final String ONBOARDING_BAIDU_ENABLE_ACTION = "Enable Baidu Privacy";

    @NotNull
    public static final String ONBOARDING_BAIDU_SCREEN_CONTENT = "tools/onboardtutorial/mapPrivacyPrompt";

    @NotNull
    public static final String ONBOARDING_BLUETOOTH_CUSTOM_PROMPT_OK_ACTION = "BluetoothCustomPromptOK";

    @NotNull
    public static final String ONBOARDING_BLUETOOTH_CUSTOM_PROMPT_OK_CONTENT = "tools/onboardtutorial/bluetoothcustomprompt";

    @NotNull
    public static final String ONBOARDING_BLUETOOTH_ENABLE_ACTION = "Enable Bluetooth Services";

    @NotNull
    public static final String ONBOARDING_BLUETOOTH_SCREEN_CONTENT = "tools/onboardtutorial/bluetooth";

    @NotNull
    public static final String ONBOARDING_LINK_CATEGORY = "OnboardTutorial";

    @NotNull
    public static final String ONBOARDING_LOCATION_CUSTOM_PROMPT_OK_ACTION = "LocationCustomPromptOK";

    @NotNull
    public static final String ONBOARDING_LOCATION_CUSTOM_PROMPT_OK_CONTENT = "tools/onboardtutorial/locationcustomprompt";

    @NotNull
    public static final String ONBOARDING_LOCATION_ENABLE_ACTION = "Enable Location Services";

    @NotNull
    public static final String ONBOARDING_LOCATION_SCREEN_CONTENT = "tools/onboardtutorial/location";

    @NotNull
    public static final String ONBOARDING_LOCATION_SKIP_ACTION = "Skip This Step";

    @NotNull
    public static final String ONBOARDING_PAGE_DETAILNAME_BAIDU = "Baidu Privacy";

    @NotNull
    public static final String ONBOARDING_PAGE_DETAILNAME_BLUETOOTH = "Bluetooth";

    @NotNull
    public static final String ONBOARDING_PAGE_DETAILNAME_LOCATION = "Location";

    @NotNull
    public static final String ONBOARDING_PAGE_DETAILNAME_NOTIFICATIONS = "Notifications";

    @NotNull
    public static final String ONBOARDING_PAGE_DETAILNAME_START = "Start";

    @NotNull
    public static final String ONBOARDING_START_SCREEN_CONTENT = "tools/onboardtutorial/start";

    @NotNull
    public static final String ONE_SOURCE_ID = "onesourceid";

    @NotNull
    public static final String ON_PROPERTY = "onProperty";

    @NotNull
    public static final String ORDER_CONFIRMATION = "order/confirmation";

    @NotNull
    public static final String PAGE_DETAILNAME = "page.detailname";

    @NotNull
    public static final String PAGE_DETAIL_NAME = "page.detailName";

    @NotNull
    public static final String PARK_HOURS = "ParkHours";

    @NotNull
    public static final String PERMISSION_ALWAYS = "Always";

    @NotNull
    public static final String PERMISSION_NEVER = "Never";

    @NotNull
    public static final String PERMISSION_STATE = "permission.state";

    @NotNull
    public static final String PERMISSION_WHILE_IN_USE = "While in Use";

    @NotNull
    public static final String PRIMARY_BUTTON_ACTION = "VideoContentButton1";

    @NotNull
    public static final String PRIMARY_BUTTON_ID = "PrimaryButton";

    @NotNull
    public static final String RECOMMENDER_OFFER = "RecommenderOffer";

    @NotNull
    public static final String RESORT_RESERVATION_ACTION_NAME = "ResortReservation";

    @NotNull
    public static final String RESULTS_KEY = "search.results";

    @NotNull
    public static final String SCREEN_VARIANT = "screen.variant";

    @NotNull
    public static final String SECONDARY_BUTTON_ACTION = "VideoContentButton2";

    @NotNull
    public static final String SECONDARY_BUTTON_ID = "SecondaryButton";

    @NotNull
    public static final String SERVICE_RESPONSE = "service.response";

    @NotNull
    public static final String SIGN_IN_LINK_CATEGORY = "SignIn";

    @NotNull
    public static final String STATUS = "status";

    @NotNull
    public static final String SWGE_HUB = "swgeHub";

    @NotNull
    public static final String TEMPLATE = "templateType";

    @NotNull
    public static final String TILES = "tiles";

    @NotNull
    public static final String TILE_NAME = "tilename";

    @NotNull
    public static final String TODAY = "Today";

    @NotNull
    public static final String TRACK_DASHBOARD = "trackDashboard";

    @NotNull
    public static final String UNDEFINED = "Undefined:Undefined:Undefined";

    @NotNull
    public static final String UNKNOWN = "unknown";

    @NotNull
    public static final String USER_SETTINGS_ACTION = "User Settings";

    @NotNull
    public static final String USER_SETTINGS_BLUETOOTH = "bluetooth";

    @NotNull
    public static final String USER_SETTINGS_BLUETOOTH_BACKGROUND = "bluetooth.background";

    @NotNull
    public static final String USER_SETTINGS_LOCATION_DEVICE = "location.device";

    @NotNull
    public static final String USER_SETTINGS_LOCATION_INFO = "location.info";

    @NotNull
    public static final String USER_SETTINGS_LOCATION_PRECISE = "location.precise";

    @NotNull
    public static final String USER_SETTINGS_OPTIN = "optin";

    @NotNull
    public static final String VIDEO_BACKWARD = "VideoBackward";

    @NotNull
    public static final String VIDEO_CATEGORY = "InAppVideo";

    @NotNull
    public static final String VIDEO_COMPLETION = "videoCompletion";

    @NotNull
    public static final String VIDEO_CONTENT_BUTTON_TEXT = "Video | Content  | Button | Text";

    @NotNull
    public static final String VIDEO_CONTENT_BUTTON_TILE_AREA = "Video | Content  | Button | Tile Area";

    @NotNull
    public static final String VIDEO_DISCOVERY_SOURCE = "discovery.source";

    @NotNull
    public static final String VIDEO_END = "VideoEnd";

    @NotNull
    public static final String VIDEO_ERROR = "ErrorVideo";

    @NotNull
    public static final String VIDEO_FORWARD = "VideoForward";

    @NotNull
    public static final String VIDEO_FULL_SCREEN_CONTENT = "content/InAppVideo";

    @NotNull
    public static final String VIDEO_LINK_TYPE_TILE_AREA = "TileArea";

    @NotNull
    public static final String VIDEO_MAX_PROGRESS_EVENT = "&&events";

    @NotNull
    public static final String VIDEO_NETWORK_ERROR = "ErrorNetwork";

    @NotNull
    public static final String VIDEO_PAUSE = "VideoPause";

    @NotNull
    public static final String VIDEO_START = "VideoStart";

    @NotNull
    public static final String VIDEO_VOLUME_CHANGE = "Volume_Change";

    @NotNull
    public static final String VIDEO_VOLUME_MUTE = "Volume_Off";

    @NotNull
    public static final String VIDEO_VOLUME_UNMUTE = "Volume_On";

    @NotNull
    public static final String VIEW_TYPE = "view.type";

    @NotNull
    public static final String VIEW_TYPE_DETAIL = "Detail";

    @NotNull
    public static final String VIEW_TYPE_MAP = "Map";

    @NotNull
    public static final String WALK_UP_ACTION_JOIN_WALK_UP_LIST = "JoinWalkUpList";

    @NotNull
    public static final String WALK_UP_JOIN = "JoinWalkUp";

    @NotNull
    public static final String WALK_UP_LINK_CATEGORY = "DineDetail";

    @NotNull
    public static final String WALK_UP_LOCATION_KEY = "location";

    @NotNull
    public static final String WALK_UP_SCREEN_VARIANT_SEARCH = "Search";

    @NotNull
    public static final String WALK_UP_SEARCH_WINDOW_KEY = "search.window";

    @NotNull
    public static final String WALK_UP_STORE_DINE_WALK_UP = "DineWalkUp";

    @NotNull
    public static final String WALK_UP_STORE_KEY = "store";

    @NotNull
    public static final String WATERMARKED = "watermarked";

    @NotNull
    public static final String WEB_LINK_ACTION = "WebLink";

    private a() {
    }

    @JvmStatic
    @NotNull
    public static final String a(boolean value) {
        return value ? "1" : "0";
    }
}
