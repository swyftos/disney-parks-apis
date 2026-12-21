package androidx.test.uiautomator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class Configurator {
    private static Configurator sConfigurator;
    private long mWaitForIdleTimeout = 10000;
    private long mWaitForSelector = 10000;
    private long mWaitForActionAcknowledgment = 3000;
    private long mScrollEventWaitTimeout = 200;
    private long mKeyInjectionDelay = 0;
    private int mToolType = 1;
    private int mUiAutomationFlags = 0;

    private Configurator() {
    }

    public static Configurator getInstance() {
        if (sConfigurator == null) {
            sConfigurator = new Configurator();
        }
        return sConfigurator;
    }

    public Configurator setWaitForIdleTimeout(long j) {
        this.mWaitForIdleTimeout = j;
        return this;
    }

    public long getWaitForIdleTimeout() {
        return this.mWaitForIdleTimeout;
    }

    public Configurator setWaitForSelectorTimeout(long j) {
        this.mWaitForSelector = j;
        return this;
    }

    public long getWaitForSelectorTimeout() {
        return this.mWaitForSelector;
    }

    public Configurator setScrollAcknowledgmentTimeout(long j) {
        this.mScrollEventWaitTimeout = j;
        return this;
    }

    public long getScrollAcknowledgmentTimeout() {
        return this.mScrollEventWaitTimeout;
    }

    public Configurator setActionAcknowledgmentTimeout(long j) {
        this.mWaitForActionAcknowledgment = j;
        return this;
    }

    public long getActionAcknowledgmentTimeout() {
        return this.mWaitForActionAcknowledgment;
    }

    public Configurator setKeyInjectionDelay(long j) {
        this.mKeyInjectionDelay = j;
        return this;
    }

    public long getKeyInjectionDelay() {
        return this.mKeyInjectionDelay;
    }

    public Configurator setToolType(int i) {
        this.mToolType = i;
        return this;
    }

    public int getToolType() {
        return this.mToolType;
    }

    public Configurator setUiAutomationFlags(int i) {
        this.mUiAutomationFlags = i;
        return this;
    }

    public int getUiAutomationFlags() {
        return this.mUiAutomationFlags;
    }
}
