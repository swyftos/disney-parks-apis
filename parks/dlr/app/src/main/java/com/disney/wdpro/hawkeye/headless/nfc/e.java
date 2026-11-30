package com.disney.wdpro.hawkeye.headless.nfc;

import android.nfc.NfcAdapter;
import android.nfc.Tag;
import android.os.Bundle;
import androidx.lifecycle.d0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ym0.g;
import ym0.j;
import zm0.i;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 #2\u00020\u0001:\u0002\u0010$B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0011J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/e;", "Landroidx/lifecycle/d0;", "Landroidx/appcompat/app/d;", "activity", "Landroid/nfc/NfcAdapter;", "nfcAdapter", "Lcom/disney/wdpro/hawkeye/headless/nfc/e$b;", "config", "<init>", "(Landroidx/appcompat/app/d;Landroid/nfc/NfcAdapter;Lcom/disney/wdpro/hawkeye/headless/nfc/e$b;)V", "Landroid/nfc/Tag;", "tag", "Lst/a;", "c", "(Landroid/nfc/Tag;)Lst/a;", StringUtils.EMPTY, "b", "()V", "onStart", "onPause", "d", "Landroidx/appcompat/app/d;", "Landroid/nfc/NfcAdapter;", "Lcom/disney/wdpro/hawkeye/headless/nfc/e$b;", "Lym0/g;", "response", "Lym0/g;", "Lzm0/i;", "results", "Lzm0/i;", "e", "()Lzm0/i;", "Landroid/nfc/NfcAdapter$ReaderCallback;", "readerCallback", "Landroid/nfc/NfcAdapter$ReaderCallback;", "Companion", "a", "hawkeye-headless-nfc_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class e implements d0 {
    private static final int EXTRA_READER_PRESENCE_CHECK_DELAY = 3000;

    @NotNull
    private static final Bundle NFC_EXTRA_READER_DEFAULT_OPTIONS;
    private static final int NFC_READER_MODE_DEFAULT_FLAGS = 1;

    @NotNull
    private final androidx.appcompat.app.d activity;

    @NotNull
    private final Config config;

    @NotNull
    private final NfcAdapter nfcAdapter;

    @NotNull
    private final NfcAdapter.ReaderCallback readerCallback;

    @NotNull
    private final g<st.a> response;

    @NotNull
    private final i<st.a> results;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.nfc.e$b, reason: from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/e$b;", StringUtils.EMPTY, StringUtils.EMPTY, "autoLifecycle", "Lcom/disney/wdpro/hawkeye/headless/nfc/f;", "nfcTagDecoder", "<init>", "(ZLcom/disney/wdpro/hawkeye/headless/nfc/f;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "a", "()Z", "Lcom/disney/wdpro/hawkeye/headless/nfc/f;", "b", "()Lcom/disney/wdpro/hawkeye/headless/nfc/f;", "hawkeye-headless-nfc_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Config {
        private final boolean autoLifecycle;

        @NotNull
        private final f nfcTagDecoder;

        public Config(boolean z, @NotNull f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "nfcTagDecoder");
            this.autoLifecycle = z;
            this.nfcTagDecoder = fVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAutoLifecycle() {
            return this.autoLifecycle;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final f getNfcTagDecoder() {
            return this.nfcTagDecoder;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return this.autoLifecycle == config.autoLifecycle && Intrinsics.areEqual(this.nfcTagDecoder, config.nfcTagDecoder);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.autoLifecycle) * 31) + this.nfcTagDecoder.hashCode();
        }

        @NotNull
        public String toString() {
            return "Config(autoLifecycle=" + this.autoLifecycle + ", nfcTagDecoder=" + this.nfcTagDecoder + ")";
        }
    }

    static {
        Bundle bundle = new Bundle();
        bundle.putInt("presence", EXTRA_READER_PRESENCE_CHECK_DELAY);
        NFC_EXTRA_READER_DEFAULT_OPTIONS = bundle;
    }

    public e(@NotNull androidx.appcompat.app.d dVar, @NotNull NfcAdapter nfcAdapter, @NotNull Config config) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Intrinsics.checkNotNullParameter(nfcAdapter, "nfcAdapter");
        Intrinsics.checkNotNullParameter(config, "config");
        this.activity = dVar;
        this.nfcAdapter = nfcAdapter;
        this.config = config;
        g<st.a> gVarB = j.b(-1, (ym0.a) null, (Function1) null, 6, (Object) null);
        this.response = gVarB;
        this.results = k.X(gVarB);
        this.readerCallback = new NfcAdapter.ReaderCallback() { // from class: com.disney.wdpro.hawkeye.headless.nfc.d
            @Override // android.nfc.NfcAdapter.ReaderCallback
            public final void onTagDiscovered(Tag tag) {
                e.f(this.a, tag);
            }
        };
    }

    private final st.a c(Tag tag) {
        return f.a(this.config.getNfcTagDecoder(), tag, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(e eVar, Tag tag) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            LogInstrumentation.d("NFC", "Scanning Tag: " + tag.getId());
            st.a aVarC = eVar.c(tag);
            LogInstrumentation.d("NFC", "Guest Id Found: " + aVarC);
            obj = Result.constructor-impl(ym0.k.b(eVar.response.e(aVarC)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    public final void b() {
        if (this.config.getAutoLifecycle()) {
            this.activity.getLifecycle().a(this);
        }
        this.nfcAdapter.enableReaderMode(this.activity, this.readerCallback, 1, NFC_EXTRA_READER_DEFAULT_OPTIONS);
    }

    public final void d() {
        this.nfcAdapter.disableReaderMode(this.activity);
        this.activity.getLifecycle().d(this);
    }

    @NotNull
    public final i<st.a> e() {
        return this.results;
    }

    @t0(u.a.ON_PAUSE)
    public final void onPause() {
        LogInstrumentation.d("NFC", "Disabling Reader Mode");
        this.nfcAdapter.disableReaderMode(this.activity);
    }

    @t0(u.a.ON_RESUME)
    public final void onStart() {
        LogInstrumentation.d("NFC", "Enabling Reader Mode");
        this.nfcAdapter.enableReaderMode(this.activity, this.readerCallback, 1, NFC_EXTRA_READER_DEFAULT_OPTIONS);
    }
}
