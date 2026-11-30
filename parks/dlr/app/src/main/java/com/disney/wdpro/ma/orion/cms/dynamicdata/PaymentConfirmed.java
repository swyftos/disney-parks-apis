package com.disney.wdpro.ma.orion.cms.dynamicdata;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b~\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÝ\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010-\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010/\u001a\u0004\u0018\u00010\u0003\u0012\b\u00100\u001a\u0004\u0018\u00010\u0003\u0012\b\u00101\u001a\u0004\u0018\u00010\u0003\u0012\b\u00102\u001a\u0004\u0018\u00010\u0003\u0012\b\u00103\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b4\u00105J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¾\u0004\u0010\u0097\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0016\u0010\u0098\u0001\u001a\u00030\u0099\u00012\t\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000b\u0010\u009b\u0001\u001a\u00030\u009c\u0001HÖ\u0001J\n\u0010\u009d\u0001\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u00107R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u00107R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u00107R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u00107R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u00107R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u00107R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u00107R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u00107R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u00107R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u00107R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u00107R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u00107R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u00107R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u00107R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u00107R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u00107R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u00107R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u00107R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u00107R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u00107R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bP\u00107R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u00107R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u00107R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u00107R\u0013\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u00107R\u0013\u0010!\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bU\u00107R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u00107R\u0013\u0010#\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bW\u00107R\u0013\u0010$\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u00107R\u0013\u0010%\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bY\u00107R\u0013\u0010&\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bZ\u00107R\u0013\u0010'\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b[\u00107R\u0013\u0010(\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\\\u00107R\u0013\u0010)\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b]\u00107R\u0013\u0010*\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b^\u00107R\u0013\u0010+\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b_\u00107R\u0013\u0010,\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b`\u00107R\u0013\u0010-\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\ba\u00107R\u0013\u0010.\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bb\u00107R\u0013\u0010/\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bc\u00107R\u0013\u00100\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bd\u00107R\u0013\u00101\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\be\u00107R\u0013\u00102\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bf\u00107R\u0013\u00103\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bg\u00107¨\u0006\u009e\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PaymentConfirmed;", "", "screenTitle", "", "screenTitleAccessibility", "heroImage", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro$HeroImage;", "genieConfirmationMessage", "genieConfirmationMessageAccessibility", "expeditedAccessConfirmationMessage", "expeditedAccessConfirmationMessageAccessibility", "confirmationNumber", "confirmationNumberAccessibility", "orderDate", "orderDateAccessibility", "genieServiceTitle", "genieServiceTitleAccessibility", "expeditedAccessTitle", "expeditedAccessTitleAccessibility", "validOn", "validOnAccessibility", "redeemBetween", "redeemBetweenAccessibility", "pricePerGuest", "pricePerGuestAccessibility", "importantDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ImportantDetails;", "partySectionTitle", "partySectionTitleAccessibility", "emailTitle", "emailAccessibility", "phoneTitle", "phoneAccessibility", "subTotal", "subTotalAccessibility", "subTotalGuestsTemplate", "subTotalGuestsTemplateAccessibility", "taxTitle", "taxAccessibility", "totalOrderPrice", "totalOrderPriceAccessibility", "paidWithTitle", "paidWithAccessibility", "cardInformation", "authorizationTitle", "authorizationAccessibility", "rrnTitle", "rrnAccessibility", "contactUsTitle", "contactUsDescription", "cta", "ctaAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro$HeroImage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ImportantDetails;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScreenTitle", "()Ljava/lang/String;", "getScreenTitleAccessibility", "getHeroImage", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro$HeroImage;", "getGenieConfirmationMessage", "getGenieConfirmationMessageAccessibility", "getExpeditedAccessConfirmationMessage", "getExpeditedAccessConfirmationMessageAccessibility", "getConfirmationNumber", "getConfirmationNumberAccessibility", "getOrderDate", "getOrderDateAccessibility", "getGenieServiceTitle", "getGenieServiceTitleAccessibility", "getExpeditedAccessTitle", "getExpeditedAccessTitleAccessibility", "getValidOn", "getValidOnAccessibility", "getRedeemBetween", "getRedeemBetweenAccessibility", "getPricePerGuest", "getPricePerGuestAccessibility", "getImportantDetails", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ImportantDetails;", "getPartySectionTitle", "getPartySectionTitleAccessibility", "getEmailTitle", "getEmailAccessibility", "getPhoneTitle", "getPhoneAccessibility", "getSubTotal", "getSubTotalAccessibility", "getSubTotalGuestsTemplate", "getSubTotalGuestsTemplateAccessibility", "getTaxTitle", "getTaxAccessibility", "getTotalOrderPrice", "getTotalOrderPriceAccessibility", "getPaidWithTitle", "getPaidWithAccessibility", "getCardInformation", "getAuthorizationTitle", "getAuthorizationAccessibility", "getRrnTitle", "getRrnAccessibility", "getContactUsTitle", "getContactUsDescription", "getCta", "getCtaAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PaymentConfirmed {

    @Nullable
    private final String authorizationAccessibility;

    @Nullable
    private final String authorizationTitle;

    @Nullable
    private final String cardInformation;

    @Nullable
    private final String confirmationNumber;

    @Nullable
    private final String confirmationNumberAccessibility;

    @Nullable
    private final String contactUsDescription;

    @Nullable
    private final String contactUsTitle;

    @Nullable
    private final String cta;

    @Nullable
    private final String ctaAccessibility;

    @Nullable
    private final String emailAccessibility;

    @Nullable
    private final String emailTitle;

    @Nullable
    private final String expeditedAccessConfirmationMessage;

    @Nullable
    private final String expeditedAccessConfirmationMessageAccessibility;

    @Nullable
    private final String expeditedAccessTitle;

    @Nullable
    private final String expeditedAccessTitleAccessibility;

    @Nullable
    private final String genieConfirmationMessage;

    @Nullable
    private final String genieConfirmationMessageAccessibility;

    @Nullable
    private final String genieServiceTitle;

    @Nullable
    private final String genieServiceTitleAccessibility;

    @Nullable
    private final OrionLandingIntro.HeroImage heroImage;

    @Nullable
    private final ImportantDetails importantDetails;

    @Nullable
    private final String orderDate;

    @Nullable
    private final String orderDateAccessibility;

    @Nullable
    private final String paidWithAccessibility;

    @Nullable
    private final String paidWithTitle;

    @Nullable
    private final String partySectionTitle;

    @Nullable
    private final String partySectionTitleAccessibility;

    @Nullable
    private final String phoneAccessibility;

    @Nullable
    private final String phoneTitle;

    @Nullable
    private final String pricePerGuest;

    @Nullable
    private final String pricePerGuestAccessibility;

    @Nullable
    private final String redeemBetween;

    @Nullable
    private final String redeemBetweenAccessibility;

    @Nullable
    private final String rrnAccessibility;

    @Nullable
    private final String rrnTitle;

    @Nullable
    private final String screenTitle;

    @Nullable
    private final String screenTitleAccessibility;

    @Nullable
    private final String subTotal;

    @Nullable
    private final String subTotalAccessibility;

    @Nullable
    private final String subTotalGuestsTemplate;

    @Nullable
    private final String subTotalGuestsTemplateAccessibility;

    @Nullable
    private final String taxAccessibility;

    @Nullable
    private final String taxTitle;

    @Nullable
    private final String totalOrderPrice;

    @Nullable
    private final String totalOrderPriceAccessibility;

    @Nullable
    private final String validOn;

    @Nullable
    private final String validOnAccessibility;

    public PaymentConfirmed(@Nullable String str, @Nullable String str2, @Nullable OrionLandingIntro.HeroImage heroImage, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable String str20, @Nullable ImportantDetails importantDetails, @Nullable String str21, @Nullable String str22, @Nullable String str23, @Nullable String str24, @Nullable String str25, @Nullable String str26, @Nullable String str27, @Nullable String str28, @Nullable String str29, @Nullable String str30, @Nullable String str31, @Nullable String str32, @Nullable String str33, @Nullable String str34, @Nullable String str35, @Nullable String str36, @Nullable String str37, @Nullable String str38, @Nullable String str39, @Nullable String str40, @Nullable String str41, @Nullable String str42, @Nullable String str43, @Nullable String str44, @Nullable String str45) {
        this.screenTitle = str;
        this.screenTitleAccessibility = str2;
        this.heroImage = heroImage;
        this.genieConfirmationMessage = str3;
        this.genieConfirmationMessageAccessibility = str4;
        this.expeditedAccessConfirmationMessage = str5;
        this.expeditedAccessConfirmationMessageAccessibility = str6;
        this.confirmationNumber = str7;
        this.confirmationNumberAccessibility = str8;
        this.orderDate = str9;
        this.orderDateAccessibility = str10;
        this.genieServiceTitle = str11;
        this.genieServiceTitleAccessibility = str12;
        this.expeditedAccessTitle = str13;
        this.expeditedAccessTitleAccessibility = str14;
        this.validOn = str15;
        this.validOnAccessibility = str16;
        this.redeemBetween = str17;
        this.redeemBetweenAccessibility = str18;
        this.pricePerGuest = str19;
        this.pricePerGuestAccessibility = str20;
        this.importantDetails = importantDetails;
        this.partySectionTitle = str21;
        this.partySectionTitleAccessibility = str22;
        this.emailTitle = str23;
        this.emailAccessibility = str24;
        this.phoneTitle = str25;
        this.phoneAccessibility = str26;
        this.subTotal = str27;
        this.subTotalAccessibility = str28;
        this.subTotalGuestsTemplate = str29;
        this.subTotalGuestsTemplateAccessibility = str30;
        this.taxTitle = str31;
        this.taxAccessibility = str32;
        this.totalOrderPrice = str33;
        this.totalOrderPriceAccessibility = str34;
        this.paidWithTitle = str35;
        this.paidWithAccessibility = str36;
        this.cardInformation = str37;
        this.authorizationTitle = str38;
        this.authorizationAccessibility = str39;
        this.rrnTitle = str40;
        this.rrnAccessibility = str41;
        this.contactUsTitle = str42;
        this.contactUsDescription = str43;
        this.cta = str44;
        this.ctaAccessibility = str45;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getOrderDate() {
        return this.orderDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getOrderDateAccessibility() {
        return this.orderDateAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getGenieServiceTitle() {
        return this.genieServiceTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getGenieServiceTitleAccessibility() {
        return this.genieServiceTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getExpeditedAccessTitle() {
        return this.expeditedAccessTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getExpeditedAccessTitleAccessibility() {
        return this.expeditedAccessTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getValidOn() {
        return this.validOn;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getValidOnAccessibility() {
        return this.validOnAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getRedeemBetween() {
        return this.redeemBetween;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getRedeemBetweenAccessibility() {
        return this.redeemBetweenAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScreenTitleAccessibility() {
        return this.screenTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getPricePerGuest() {
        return this.pricePerGuest;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getPricePerGuestAccessibility() {
        return this.pricePerGuestAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final ImportantDetails getImportantDetails() {
        return this.importantDetails;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getPartySectionTitleAccessibility() {
        return this.partySectionTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getEmailTitle() {
        return this.emailTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getEmailAccessibility() {
        return this.emailAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getPhoneTitle() {
        return this.phoneTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getPhoneAccessibility() {
        return this.phoneAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getSubTotal() {
        return this.subTotal;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionLandingIntro.HeroImage getHeroImage() {
        return this.heroImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getSubTotalAccessibility() {
        return this.subTotalAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getSubTotalGuestsTemplate() {
        return this.subTotalGuestsTemplate;
    }

    @Nullable
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getSubTotalGuestsTemplateAccessibility() {
        return this.subTotalGuestsTemplateAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getTaxTitle() {
        return this.taxTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getTaxAccessibility() {
        return this.taxAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getTotalOrderPrice() {
        return this.totalOrderPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getTotalOrderPriceAccessibility() {
        return this.totalOrderPriceAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getPaidWithTitle() {
        return this.paidWithTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getPaidWithAccessibility() {
        return this.paidWithAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component39, reason: from getter */
    public final String getCardInformation() {
        return this.cardInformation;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGenieConfirmationMessage() {
        return this.genieConfirmationMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getAuthorizationTitle() {
        return this.authorizationTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component41, reason: from getter */
    public final String getAuthorizationAccessibility() {
        return this.authorizationAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component42, reason: from getter */
    public final String getRrnTitle() {
        return this.rrnTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component43, reason: from getter */
    public final String getRrnAccessibility() {
        return this.rrnAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component44, reason: from getter */
    public final String getContactUsTitle() {
        return this.contactUsTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component45, reason: from getter */
    public final String getContactUsDescription() {
        return this.contactUsDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component46, reason: from getter */
    public final String getCta() {
        return this.cta;
    }

    @Nullable
    /* JADX INFO: renamed from: component47, reason: from getter */
    public final String getCtaAccessibility() {
        return this.ctaAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGenieConfirmationMessageAccessibility() {
        return this.genieConfirmationMessageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExpeditedAccessConfirmationMessage() {
        return this.expeditedAccessConfirmationMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getExpeditedAccessConfirmationMessageAccessibility() {
        return this.expeditedAccessConfirmationMessageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getConfirmationNumberAccessibility() {
        return this.confirmationNumberAccessibility;
    }

    @NotNull
    public final PaymentConfirmed copy(@Nullable String screenTitle, @Nullable String screenTitleAccessibility, @Nullable OrionLandingIntro.HeroImage heroImage, @Nullable String genieConfirmationMessage, @Nullable String genieConfirmationMessageAccessibility, @Nullable String expeditedAccessConfirmationMessage, @Nullable String expeditedAccessConfirmationMessageAccessibility, @Nullable String confirmationNumber, @Nullable String confirmationNumberAccessibility, @Nullable String orderDate, @Nullable String orderDateAccessibility, @Nullable String genieServiceTitle, @Nullable String genieServiceTitleAccessibility, @Nullable String expeditedAccessTitle, @Nullable String expeditedAccessTitleAccessibility, @Nullable String validOn, @Nullable String validOnAccessibility, @Nullable String redeemBetween, @Nullable String redeemBetweenAccessibility, @Nullable String pricePerGuest, @Nullable String pricePerGuestAccessibility, @Nullable ImportantDetails importantDetails, @Nullable String partySectionTitle, @Nullable String partySectionTitleAccessibility, @Nullable String emailTitle, @Nullable String emailAccessibility, @Nullable String phoneTitle, @Nullable String phoneAccessibility, @Nullable String subTotal, @Nullable String subTotalAccessibility, @Nullable String subTotalGuestsTemplate, @Nullable String subTotalGuestsTemplateAccessibility, @Nullable String taxTitle, @Nullable String taxAccessibility, @Nullable String totalOrderPrice, @Nullable String totalOrderPriceAccessibility, @Nullable String paidWithTitle, @Nullable String paidWithAccessibility, @Nullable String cardInformation, @Nullable String authorizationTitle, @Nullable String authorizationAccessibility, @Nullable String rrnTitle, @Nullable String rrnAccessibility, @Nullable String contactUsTitle, @Nullable String contactUsDescription, @Nullable String cta, @Nullable String ctaAccessibility) {
        return new PaymentConfirmed(screenTitle, screenTitleAccessibility, heroImage, genieConfirmationMessage, genieConfirmationMessageAccessibility, expeditedAccessConfirmationMessage, expeditedAccessConfirmationMessageAccessibility, confirmationNumber, confirmationNumberAccessibility, orderDate, orderDateAccessibility, genieServiceTitle, genieServiceTitleAccessibility, expeditedAccessTitle, expeditedAccessTitleAccessibility, validOn, validOnAccessibility, redeemBetween, redeemBetweenAccessibility, pricePerGuest, pricePerGuestAccessibility, importantDetails, partySectionTitle, partySectionTitleAccessibility, emailTitle, emailAccessibility, phoneTitle, phoneAccessibility, subTotal, subTotalAccessibility, subTotalGuestsTemplate, subTotalGuestsTemplateAccessibility, taxTitle, taxAccessibility, totalOrderPrice, totalOrderPriceAccessibility, paidWithTitle, paidWithAccessibility, cardInformation, authorizationTitle, authorizationAccessibility, rrnTitle, rrnAccessibility, contactUsTitle, contactUsDescription, cta, ctaAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentConfirmed)) {
            return false;
        }
        PaymentConfirmed paymentConfirmed = (PaymentConfirmed) other;
        return Intrinsics.areEqual(this.screenTitle, paymentConfirmed.screenTitle) && Intrinsics.areEqual(this.screenTitleAccessibility, paymentConfirmed.screenTitleAccessibility) && Intrinsics.areEqual(this.heroImage, paymentConfirmed.heroImage) && Intrinsics.areEqual(this.genieConfirmationMessage, paymentConfirmed.genieConfirmationMessage) && Intrinsics.areEqual(this.genieConfirmationMessageAccessibility, paymentConfirmed.genieConfirmationMessageAccessibility) && Intrinsics.areEqual(this.expeditedAccessConfirmationMessage, paymentConfirmed.expeditedAccessConfirmationMessage) && Intrinsics.areEqual(this.expeditedAccessConfirmationMessageAccessibility, paymentConfirmed.expeditedAccessConfirmationMessageAccessibility) && Intrinsics.areEqual(this.confirmationNumber, paymentConfirmed.confirmationNumber) && Intrinsics.areEqual(this.confirmationNumberAccessibility, paymentConfirmed.confirmationNumberAccessibility) && Intrinsics.areEqual(this.orderDate, paymentConfirmed.orderDate) && Intrinsics.areEqual(this.orderDateAccessibility, paymentConfirmed.orderDateAccessibility) && Intrinsics.areEqual(this.genieServiceTitle, paymentConfirmed.genieServiceTitle) && Intrinsics.areEqual(this.genieServiceTitleAccessibility, paymentConfirmed.genieServiceTitleAccessibility) && Intrinsics.areEqual(this.expeditedAccessTitle, paymentConfirmed.expeditedAccessTitle) && Intrinsics.areEqual(this.expeditedAccessTitleAccessibility, paymentConfirmed.expeditedAccessTitleAccessibility) && Intrinsics.areEqual(this.validOn, paymentConfirmed.validOn) && Intrinsics.areEqual(this.validOnAccessibility, paymentConfirmed.validOnAccessibility) && Intrinsics.areEqual(this.redeemBetween, paymentConfirmed.redeemBetween) && Intrinsics.areEqual(this.redeemBetweenAccessibility, paymentConfirmed.redeemBetweenAccessibility) && Intrinsics.areEqual(this.pricePerGuest, paymentConfirmed.pricePerGuest) && Intrinsics.areEqual(this.pricePerGuestAccessibility, paymentConfirmed.pricePerGuestAccessibility) && Intrinsics.areEqual(this.importantDetails, paymentConfirmed.importantDetails) && Intrinsics.areEqual(this.partySectionTitle, paymentConfirmed.partySectionTitle) && Intrinsics.areEqual(this.partySectionTitleAccessibility, paymentConfirmed.partySectionTitleAccessibility) && Intrinsics.areEqual(this.emailTitle, paymentConfirmed.emailTitle) && Intrinsics.areEqual(this.emailAccessibility, paymentConfirmed.emailAccessibility) && Intrinsics.areEqual(this.phoneTitle, paymentConfirmed.phoneTitle) && Intrinsics.areEqual(this.phoneAccessibility, paymentConfirmed.phoneAccessibility) && Intrinsics.areEqual(this.subTotal, paymentConfirmed.subTotal) && Intrinsics.areEqual(this.subTotalAccessibility, paymentConfirmed.subTotalAccessibility) && Intrinsics.areEqual(this.subTotalGuestsTemplate, paymentConfirmed.subTotalGuestsTemplate) && Intrinsics.areEqual(this.subTotalGuestsTemplateAccessibility, paymentConfirmed.subTotalGuestsTemplateAccessibility) && Intrinsics.areEqual(this.taxTitle, paymentConfirmed.taxTitle) && Intrinsics.areEqual(this.taxAccessibility, paymentConfirmed.taxAccessibility) && Intrinsics.areEqual(this.totalOrderPrice, paymentConfirmed.totalOrderPrice) && Intrinsics.areEqual(this.totalOrderPriceAccessibility, paymentConfirmed.totalOrderPriceAccessibility) && Intrinsics.areEqual(this.paidWithTitle, paymentConfirmed.paidWithTitle) && Intrinsics.areEqual(this.paidWithAccessibility, paymentConfirmed.paidWithAccessibility) && Intrinsics.areEqual(this.cardInformation, paymentConfirmed.cardInformation) && Intrinsics.areEqual(this.authorizationTitle, paymentConfirmed.authorizationTitle) && Intrinsics.areEqual(this.authorizationAccessibility, paymentConfirmed.authorizationAccessibility) && Intrinsics.areEqual(this.rrnTitle, paymentConfirmed.rrnTitle) && Intrinsics.areEqual(this.rrnAccessibility, paymentConfirmed.rrnAccessibility) && Intrinsics.areEqual(this.contactUsTitle, paymentConfirmed.contactUsTitle) && Intrinsics.areEqual(this.contactUsDescription, paymentConfirmed.contactUsDescription) && Intrinsics.areEqual(this.cta, paymentConfirmed.cta) && Intrinsics.areEqual(this.ctaAccessibility, paymentConfirmed.ctaAccessibility);
    }

    @Nullable
    public final String getAuthorizationAccessibility() {
        return this.authorizationAccessibility;
    }

    @Nullable
    public final String getAuthorizationTitle() {
        return this.authorizationTitle;
    }

    @Nullable
    public final String getCardInformation() {
        return this.cardInformation;
    }

    @Nullable
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    public final String getConfirmationNumberAccessibility() {
        return this.confirmationNumberAccessibility;
    }

    @Nullable
    public final String getContactUsDescription() {
        return this.contactUsDescription;
    }

    @Nullable
    public final String getContactUsTitle() {
        return this.contactUsTitle;
    }

    @Nullable
    public final String getCta() {
        return this.cta;
    }

    @Nullable
    public final String getCtaAccessibility() {
        return this.ctaAccessibility;
    }

    @Nullable
    public final String getEmailAccessibility() {
        return this.emailAccessibility;
    }

    @Nullable
    public final String getEmailTitle() {
        return this.emailTitle;
    }

    @Nullable
    public final String getExpeditedAccessConfirmationMessage() {
        return this.expeditedAccessConfirmationMessage;
    }

    @Nullable
    public final String getExpeditedAccessConfirmationMessageAccessibility() {
        return this.expeditedAccessConfirmationMessageAccessibility;
    }

    @Nullable
    public final String getExpeditedAccessTitle() {
        return this.expeditedAccessTitle;
    }

    @Nullable
    public final String getExpeditedAccessTitleAccessibility() {
        return this.expeditedAccessTitleAccessibility;
    }

    @Nullable
    public final String getGenieConfirmationMessage() {
        return this.genieConfirmationMessage;
    }

    @Nullable
    public final String getGenieConfirmationMessageAccessibility() {
        return this.genieConfirmationMessageAccessibility;
    }

    @Nullable
    public final String getGenieServiceTitle() {
        return this.genieServiceTitle;
    }

    @Nullable
    public final String getGenieServiceTitleAccessibility() {
        return this.genieServiceTitleAccessibility;
    }

    @Nullable
    public final OrionLandingIntro.HeroImage getHeroImage() {
        return this.heroImage;
    }

    @Nullable
    public final ImportantDetails getImportantDetails() {
        return this.importantDetails;
    }

    @Nullable
    public final String getOrderDate() {
        return this.orderDate;
    }

    @Nullable
    public final String getOrderDateAccessibility() {
        return this.orderDateAccessibility;
    }

    @Nullable
    public final String getPaidWithAccessibility() {
        return this.paidWithAccessibility;
    }

    @Nullable
    public final String getPaidWithTitle() {
        return this.paidWithTitle;
    }

    @Nullable
    public final String getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @Nullable
    public final String getPartySectionTitleAccessibility() {
        return this.partySectionTitleAccessibility;
    }

    @Nullable
    public final String getPhoneAccessibility() {
        return this.phoneAccessibility;
    }

    @Nullable
    public final String getPhoneTitle() {
        return this.phoneTitle;
    }

    @Nullable
    public final String getPricePerGuest() {
        return this.pricePerGuest;
    }

    @Nullable
    public final String getPricePerGuestAccessibility() {
        return this.pricePerGuestAccessibility;
    }

    @Nullable
    public final String getRedeemBetween() {
        return this.redeemBetween;
    }

    @Nullable
    public final String getRedeemBetweenAccessibility() {
        return this.redeemBetweenAccessibility;
    }

    @Nullable
    public final String getRrnAccessibility() {
        return this.rrnAccessibility;
    }

    @Nullable
    public final String getRrnTitle() {
        return this.rrnTitle;
    }

    @Nullable
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    public final String getScreenTitleAccessibility() {
        return this.screenTitleAccessibility;
    }

    @Nullable
    public final String getSubTotal() {
        return this.subTotal;
    }

    @Nullable
    public final String getSubTotalAccessibility() {
        return this.subTotalAccessibility;
    }

    @Nullable
    public final String getSubTotalGuestsTemplate() {
        return this.subTotalGuestsTemplate;
    }

    @Nullable
    public final String getSubTotalGuestsTemplateAccessibility() {
        return this.subTotalGuestsTemplateAccessibility;
    }

    @Nullable
    public final String getTaxAccessibility() {
        return this.taxAccessibility;
    }

    @Nullable
    public final String getTaxTitle() {
        return this.taxTitle;
    }

    @Nullable
    public final String getTotalOrderPrice() {
        return this.totalOrderPrice;
    }

    @Nullable
    public final String getTotalOrderPriceAccessibility() {
        return this.totalOrderPriceAccessibility;
    }

    @Nullable
    public final String getValidOn() {
        return this.validOn;
    }

    @Nullable
    public final String getValidOnAccessibility() {
        return this.validOnAccessibility;
    }

    public int hashCode() {
        String str = this.screenTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.screenTitleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        OrionLandingIntro.HeroImage heroImage = this.heroImage;
        int iHashCode3 = (iHashCode2 + (heroImage == null ? 0 : heroImage.hashCode())) * 31;
        String str3 = this.genieConfirmationMessage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.genieConfirmationMessageAccessibility;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.expeditedAccessConfirmationMessage;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.expeditedAccessConfirmationMessageAccessibility;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.confirmationNumber;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.confirmationNumberAccessibility;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.orderDate;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.orderDateAccessibility;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.genieServiceTitle;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.genieServiceTitleAccessibility;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.expeditedAccessTitle;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.expeditedAccessTitleAccessibility;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.validOn;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.validOnAccessibility;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.redeemBetween;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.redeemBetweenAccessibility;
        int iHashCode19 = (iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.pricePerGuest;
        int iHashCode20 = (iHashCode19 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.pricePerGuestAccessibility;
        int iHashCode21 = (iHashCode20 + (str20 == null ? 0 : str20.hashCode())) * 31;
        ImportantDetails importantDetails = this.importantDetails;
        int iHashCode22 = (iHashCode21 + (importantDetails == null ? 0 : importantDetails.hashCode())) * 31;
        String str21 = this.partySectionTitle;
        int iHashCode23 = (iHashCode22 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.partySectionTitleAccessibility;
        int iHashCode24 = (iHashCode23 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.emailTitle;
        int iHashCode25 = (iHashCode24 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.emailAccessibility;
        int iHashCode26 = (iHashCode25 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.phoneTitle;
        int iHashCode27 = (iHashCode26 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.phoneAccessibility;
        int iHashCode28 = (iHashCode27 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.subTotal;
        int iHashCode29 = (iHashCode28 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.subTotalAccessibility;
        int iHashCode30 = (iHashCode29 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.subTotalGuestsTemplate;
        int iHashCode31 = (iHashCode30 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.subTotalGuestsTemplateAccessibility;
        int iHashCode32 = (iHashCode31 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.taxTitle;
        int iHashCode33 = (iHashCode32 + (str31 == null ? 0 : str31.hashCode())) * 31;
        String str32 = this.taxAccessibility;
        int iHashCode34 = (iHashCode33 + (str32 == null ? 0 : str32.hashCode())) * 31;
        String str33 = this.totalOrderPrice;
        int iHashCode35 = (iHashCode34 + (str33 == null ? 0 : str33.hashCode())) * 31;
        String str34 = this.totalOrderPriceAccessibility;
        int iHashCode36 = (iHashCode35 + (str34 == null ? 0 : str34.hashCode())) * 31;
        String str35 = this.paidWithTitle;
        int iHashCode37 = (iHashCode36 + (str35 == null ? 0 : str35.hashCode())) * 31;
        String str36 = this.paidWithAccessibility;
        int iHashCode38 = (iHashCode37 + (str36 == null ? 0 : str36.hashCode())) * 31;
        String str37 = this.cardInformation;
        int iHashCode39 = (iHashCode38 + (str37 == null ? 0 : str37.hashCode())) * 31;
        String str38 = this.authorizationTitle;
        int iHashCode40 = (iHashCode39 + (str38 == null ? 0 : str38.hashCode())) * 31;
        String str39 = this.authorizationAccessibility;
        int iHashCode41 = (iHashCode40 + (str39 == null ? 0 : str39.hashCode())) * 31;
        String str40 = this.rrnTitle;
        int iHashCode42 = (iHashCode41 + (str40 == null ? 0 : str40.hashCode())) * 31;
        String str41 = this.rrnAccessibility;
        int iHashCode43 = (iHashCode42 + (str41 == null ? 0 : str41.hashCode())) * 31;
        String str42 = this.contactUsTitle;
        int iHashCode44 = (iHashCode43 + (str42 == null ? 0 : str42.hashCode())) * 31;
        String str43 = this.contactUsDescription;
        int iHashCode45 = (iHashCode44 + (str43 == null ? 0 : str43.hashCode())) * 31;
        String str44 = this.cta;
        int iHashCode46 = (iHashCode45 + (str44 == null ? 0 : str44.hashCode())) * 31;
        String str45 = this.ctaAccessibility;
        return iHashCode46 + (str45 != null ? str45.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentConfirmed(screenTitle=" + this.screenTitle + ", screenTitleAccessibility=" + this.screenTitleAccessibility + ", heroImage=" + this.heroImage + ", genieConfirmationMessage=" + this.genieConfirmationMessage + ", genieConfirmationMessageAccessibility=" + this.genieConfirmationMessageAccessibility + ", expeditedAccessConfirmationMessage=" + this.expeditedAccessConfirmationMessage + ", expeditedAccessConfirmationMessageAccessibility=" + this.expeditedAccessConfirmationMessageAccessibility + ", confirmationNumber=" + this.confirmationNumber + ", confirmationNumberAccessibility=" + this.confirmationNumberAccessibility + ", orderDate=" + this.orderDate + ", orderDateAccessibility=" + this.orderDateAccessibility + ", genieServiceTitle=" + this.genieServiceTitle + ", genieServiceTitleAccessibility=" + this.genieServiceTitleAccessibility + ", expeditedAccessTitle=" + this.expeditedAccessTitle + ", expeditedAccessTitleAccessibility=" + this.expeditedAccessTitleAccessibility + ", validOn=" + this.validOn + ", validOnAccessibility=" + this.validOnAccessibility + ", redeemBetween=" + this.redeemBetween + ", redeemBetweenAccessibility=" + this.redeemBetweenAccessibility + ", pricePerGuest=" + this.pricePerGuest + ", pricePerGuestAccessibility=" + this.pricePerGuestAccessibility + ", importantDetails=" + this.importantDetails + ", partySectionTitle=" + this.partySectionTitle + ", partySectionTitleAccessibility=" + this.partySectionTitleAccessibility + ", emailTitle=" + this.emailTitle + ", emailAccessibility=" + this.emailAccessibility + ", phoneTitle=" + this.phoneTitle + ", phoneAccessibility=" + this.phoneAccessibility + ", subTotal=" + this.subTotal + ", subTotalAccessibility=" + this.subTotalAccessibility + ", subTotalGuestsTemplate=" + this.subTotalGuestsTemplate + ", subTotalGuestsTemplateAccessibility=" + this.subTotalGuestsTemplateAccessibility + ", taxTitle=" + this.taxTitle + ", taxAccessibility=" + this.taxAccessibility + ", totalOrderPrice=" + this.totalOrderPrice + ", totalOrderPriceAccessibility=" + this.totalOrderPriceAccessibility + ", paidWithTitle=" + this.paidWithTitle + ", paidWithAccessibility=" + this.paidWithAccessibility + ", cardInformation=" + this.cardInformation + ", authorizationTitle=" + this.authorizationTitle + ", authorizationAccessibility=" + this.authorizationAccessibility + ", rrnTitle=" + this.rrnTitle + ", rrnAccessibility=" + this.rrnAccessibility + ", contactUsTitle=" + this.contactUsTitle + ", contactUsDescription=" + this.contactUsDescription + ", cta=" + this.cta + ", ctaAccessibility=" + this.ctaAccessibility + ")";
    }
}
