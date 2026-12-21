package com.allegion.logging.filelogging;

import android.annotation.SuppressLint;
import android.util.Log;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.contentsquare.android.core.system.DeviceInfo;
import com.michaelflisar.lumberjack.FileLoggingSetup;
import com.michaelflisar.lumberjack.FileLoggingTree;
import com.michaelflisar.lumberjack.filter.ILogFilter;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ/\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0011J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J9\u0010\u000b\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0014J/\u0010\u0015\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0011J\u0012\u0010\u0015\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J9\u0010\u0015\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0014J/\u0010\u0016\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0011J\u0012\u0010\u0016\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J9\u0010\u0016\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0014J7\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u001aJ\u001a\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016JA\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u001dH\u0002J/\u0010\u001e\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0011J\u0012\u0010\u001e\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J9\u0010\u001e\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0014J/\u0010\u001f\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0011J\u0012\u0010\u001f\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J9\u0010\u001f\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0014J/\u0010 \u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0011J\u0012\u0010 \u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J9\u0010 \u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/allegion/logging/filelogging/AlFileLoggingTree;", "Lcom/michaelflisar/lumberjack/FileLoggingTree;", "combineTags", "", "setup", "Lcom/michaelflisar/lumberjack/FileLoggingSetup;", "filter", "Lcom/michaelflisar/lumberjack/filter/ILogFilter;", "(ZLcom/michaelflisar/lumberjack/FileLoggingSetup;Lcom/michaelflisar/lumberjack/filter/ILogFilter;)V", "stackDepthError", "", "d", "", "message", "args", "", "", "(Ljava/lang/String;[Ljava/lang/Object;)V", "t", "", "(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V", "e", IntegerTokenConverter.CONVERTER_KEY, "log", "priority", "", "(ILjava/lang/String;[Ljava/lang/Object;)V", "(ILjava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V", "logSafe", "Lkotlin/Function0;", "v", DeviceInfo.WIDTH, "wtf", "AlLogging_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SuppressLint({"LogNotTimber"})
public final class AlFileLoggingTree extends FileLoggingTree {

    @NotNull
    private final String stackDepthError;

    public AlFileLoggingTree(boolean z, @Nullable FileLoggingSetup fileLoggingSetup, @Nullable ILogFilter iLogFilter) {
        super(z, fileLoggingSetup, iLogFilter);
        this.stackDepthError = "Stacktrace depth was insufficient";
    }

    public void v(@Nullable final String message, @NotNull final Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.v.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m204invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m204invoke() {
                AlFileLoggingTree alFileLoggingTree = AlFileLoggingTree.this;
                String str = message;
                Object[] objArr = args;
                super/*timber.log.Timber.Tree*/.v(str, Arrays.copyOf(objArr, objArr.length));
            }
        });
    }

    public void v(@Nullable final Throwable t, @Nullable final String message, @NotNull final Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.v.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m205invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m205invoke() {
                AlFileLoggingTree alFileLoggingTree = AlFileLoggingTree.this;
                Throwable th = t;
                String str = message;
                Object[] objArr = args;
                super/*timber.log.Timber.Tree*/.v(th, str, Arrays.copyOf(objArr, objArr.length));
            }
        });
    }

    public void v(@Nullable final Throwable t) {
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.v.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m206invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m206invoke() {
                super/*timber.log.Timber.Tree*/.v(t);
            }
        });
    }

    public void d(@Nullable final String message, @NotNull final Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.d.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m192invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m192invoke() {
                AlFileLoggingTree alFileLoggingTree = AlFileLoggingTree.this;
                String str = message;
                Object[] objArr = args;
                super/*timber.log.Timber.Tree*/.d(str, Arrays.copyOf(objArr, objArr.length));
            }
        });
    }

    public void d(@Nullable final Throwable t, @Nullable final String message, @NotNull final Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.d.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m193invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m193invoke() {
                AlFileLoggingTree alFileLoggingTree = AlFileLoggingTree.this;
                Throwable th = t;
                String str = message;
                Object[] objArr = args;
                super/*timber.log.Timber.Tree*/.d(th, str, Arrays.copyOf(objArr, objArr.length));
            }
        });
    }

    public void d(@Nullable final Throwable t) {
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.d.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m194invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m194invoke() {
                super/*timber.log.Timber.Tree*/.d(t);
            }
        });
    }

    public void i(@Nullable final String message, @NotNull final Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.i.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m198invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m198invoke() {
                AlFileLoggingTree alFileLoggingTree = AlFileLoggingTree.this;
                String str = message;
                Object[] objArr = args;
                super/*timber.log.Timber.Tree*/.i(str, Arrays.copyOf(objArr, objArr.length));
            }
        });
    }

    public void i(@Nullable final Throwable t, @Nullable final String message, @NotNull final Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.i.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m199invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m199invoke() {
                AlFileLoggingTree alFileLoggingTree = AlFileLoggingTree.this;
                Throwable th = t;
                String str = message;
                Object[] objArr = args;
                super/*timber.log.Timber.Tree*/.i(th, str, Arrays.copyOf(objArr, objArr.length));
            }
        });
    }

    public void i(@Nullable final Throwable t) {
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.i.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m200invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m200invoke() {
                super/*timber.log.Timber.Tree*/.i(t);
            }
        });
    }

    public void w(@Nullable final String message, @NotNull final Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.w.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m207invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m207invoke() {
                AlFileLoggingTree alFileLoggingTree = AlFileLoggingTree.this;
                String str = message;
                Object[] objArr = args;
                super/*timber.log.Timber.Tree*/.w(str, Arrays.copyOf(objArr, objArr.length));
            }
        });
    }

    public void w(@Nullable final Throwable t, @Nullable final String message, @NotNull final Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.w.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m208invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m208invoke() {
                AlFileLoggingTree alFileLoggingTree = AlFileLoggingTree.this;
                Throwable th = t;
                String str = message;
                Object[] objArr = args;
                super/*timber.log.Timber.Tree*/.w(th, str, Arrays.copyOf(objArr, objArr.length));
            }
        });
    }

    public void w(@Nullable final Throwable t) {
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.w.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m209invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m209invoke() {
                super/*timber.log.Timber.Tree*/.w(t);
            }
        });
    }

    public void e(@Nullable final String message, @NotNull final Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.e.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m195invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m195invoke() {
                AlFileLoggingTree alFileLoggingTree = AlFileLoggingTree.this;
                String str = message;
                Object[] objArr = args;
                super/*timber.log.Timber.Tree*/.e(str, Arrays.copyOf(objArr, objArr.length));
            }
        });
    }

    public void e(@Nullable final Throwable t, @Nullable final String message, @NotNull final Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.e.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m196invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m196invoke() {
                AlFileLoggingTree alFileLoggingTree = AlFileLoggingTree.this;
                Throwable th = t;
                String str = message;
                Object[] objArr = args;
                super/*timber.log.Timber.Tree*/.e(th, str, Arrays.copyOf(objArr, objArr.length));
            }
        });
    }

    public void e(@Nullable final Throwable t) {
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.e.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m197invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m197invoke() {
                super/*timber.log.Timber.Tree*/.e(t);
            }
        });
    }

    public void wtf(@Nullable final Throwable t) {
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.wtf.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m210invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m210invoke() {
                super/*timber.log.Timber.Tree*/.wtf(t);
            }
        });
    }

    public void wtf(@Nullable final String message, @NotNull final Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.wtf.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m211invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m211invoke() {
                AlFileLoggingTree alFileLoggingTree = AlFileLoggingTree.this;
                String str = message;
                Object[] objArr = args;
                super/*timber.log.Timber.Tree*/.wtf(str, Arrays.copyOf(objArr, objArr.length));
            }
        });
    }

    public void wtf(@Nullable final Throwable t, @Nullable final String message, @NotNull final Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.wtf.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m212invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m212invoke() {
                AlFileLoggingTree alFileLoggingTree = AlFileLoggingTree.this;
                Throwable th = t;
                String str = message;
                Object[] objArr = args;
                super/*timber.log.Timber.Tree*/.wtf(th, str, Arrays.copyOf(objArr, objArr.length));
            }
        });
    }

    public void log(final int priority, @Nullable final Throwable t) {
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.log.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m201invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m201invoke() {
                super/*timber.log.Timber.Tree*/.log(priority, t);
            }
        });
    }

    public void log(final int priority, @Nullable final String message, @NotNull final Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.log.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m202invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m202invoke() {
                AlFileLoggingTree alFileLoggingTree = AlFileLoggingTree.this;
                int i = priority;
                String str = message;
                Object[] objArr = args;
                super/*timber.log.Timber.Tree*/.log(i, str, Arrays.copyOf(objArr, objArr.length));
            }
        });
    }

    public void log(final int priority, @Nullable final Throwable t, @Nullable final String message, @NotNull final Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        logSafe(new Function0<Unit>() { // from class: com.allegion.logging.filelogging.AlFileLoggingTree.log.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m203invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m203invoke() {
                AlFileLoggingTree alFileLoggingTree = AlFileLoggingTree.this;
                int i = priority;
                Throwable th = t;
                String str = message;
                Object[] objArr = args;
                super/*timber.log.Timber.Tree*/.log(i, th, str, Arrays.copyOf(objArr, objArr.length));
            }
        });
    }

    private final void logSafe(Function0<Unit> log) {
        try {
            log.invoke();
        } catch (Exception e) {
            Log.d(AlFileLoggingTree.class.getSimpleName(), this.stackDepthError);
            String simpleName = AlFileLoggingTree.class.getSimpleName();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            Log.e(simpleName, message);
        }
    }
}
