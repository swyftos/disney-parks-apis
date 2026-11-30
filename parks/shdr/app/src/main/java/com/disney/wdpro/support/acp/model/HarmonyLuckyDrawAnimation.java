package com.disney.wdpro.support.acp.model;

import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u001b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u0014X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0014X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u0014X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0007\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\u001eR\u001e\u0010\"\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010(\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R\u0013\u0010+\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0007R\u0013\u0010-\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0007¨\u0006/"}, d2 = {"Lcom/disney/wdpro/support/acp/model/HarmonyLuckyDrawAnimation;", "Ljava/io/Serializable;", "<init>", "()V", "loadingAnimation", "", "getLoadingAnimation", "()Ljava/lang/String;", "resultAnimation", "getResultAnimation", "loadingAnimationDuration", "", "getLoadingAnimationDuration", "()J", "setLoadingAnimationDuration", "(J)V", "resultAnimationDuration", "getResultAnimationDuration", "setResultAnimationDuration", "maxRequestTime", "", "getMaxRequestTime", "()I", "showRefreshTime", "getShowRefreshTime", "getResultFrequency", "getGetResultFrequency", "loadingAnimationLocalInDisk", "getLoadingAnimationLocalInDisk", "setLoadingAnimationLocalInDisk", "(Ljava/lang/String;)V", "resultAnimationLocalInDisk", "getResultAnimationLocalInDisk", "setResultAnimationLocalInDisk", "loadingAnimationLocalInRaw", "getLoadingAnimationLocalInRaw", "()Ljava/lang/Integer;", "setLoadingAnimationLocalInRaw", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "resultAnimationLocalInRaw", "getResultAnimationLocalInRaw", "setResultAnimationLocalInRaw", "waitingMessage", "getWaitingMessage", "errorMessage", "getErrorMessage", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HarmonyLuckyDrawAnimation implements Serializable {
    private final String errorMessage;
    private final String loadingAnimation;
    private long loadingAnimationDuration;
    private String loadingAnimationLocalInDisk;
    private Integer loadingAnimationLocalInRaw;
    private final String resultAnimation;
    private long resultAnimationDuration;
    private String resultAnimationLocalInDisk;
    private Integer resultAnimationLocalInRaw;
    private final String waitingMessage;
    private final int maxRequestTime = 60;
    private final int showRefreshTime = 10;
    private final int getResultFrequency = 3;

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final int getGetResultFrequency() {
        return this.getResultFrequency;
    }

    public final String getLoadingAnimation() {
        return this.loadingAnimation;
    }

    public final long getLoadingAnimationDuration() {
        return this.loadingAnimationDuration;
    }

    public final String getLoadingAnimationLocalInDisk() {
        return this.loadingAnimationLocalInDisk;
    }

    public final Integer getLoadingAnimationLocalInRaw() {
        return this.loadingAnimationLocalInRaw;
    }

    public final int getMaxRequestTime() {
        return this.maxRequestTime;
    }

    public final String getResultAnimation() {
        return this.resultAnimation;
    }

    public final long getResultAnimationDuration() {
        return this.resultAnimationDuration;
    }

    public final String getResultAnimationLocalInDisk() {
        return this.resultAnimationLocalInDisk;
    }

    public final Integer getResultAnimationLocalInRaw() {
        return this.resultAnimationLocalInRaw;
    }

    public final int getShowRefreshTime() {
        return this.showRefreshTime;
    }

    public final String getWaitingMessage() {
        return this.waitingMessage;
    }

    public final void setLoadingAnimationDuration(long j) {
        this.loadingAnimationDuration = j;
    }

    public final void setLoadingAnimationLocalInDisk(String str) {
        this.loadingAnimationLocalInDisk = str;
    }

    public final void setLoadingAnimationLocalInRaw(Integer num) {
        this.loadingAnimationLocalInRaw = num;
    }

    public final void setResultAnimationDuration(long j) {
        this.resultAnimationDuration = j;
    }

    public final void setResultAnimationLocalInDisk(String str) {
        this.resultAnimationLocalInDisk = str;
    }

    public final void setResultAnimationLocalInRaw(Integer num) {
        this.resultAnimationLocalInRaw = num;
    }
}
