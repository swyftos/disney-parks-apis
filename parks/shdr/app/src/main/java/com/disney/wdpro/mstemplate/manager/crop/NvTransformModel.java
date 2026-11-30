package com.disney.wdpro.mstemplate.manager.crop;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.meicam.sdk.NvsVideoFx;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001c\u001a\u00020\u0000H\u0016J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\t¨\u0006!"}, d2 = {"Lcom/disney/wdpro/mstemplate/manager/crop/NvTransformModel;", "", "<init>", "()V", "transformX", "", "getTransformX", "()D", "setTransformX", "(D)V", "transformY", "getTransformY", "setTransformY", "scaleX", "getScaleX", "setScaleX", "scaleY", "getScaleY", "setScaleY", MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, "getRotation", "setRotation", "anchorX", "getAnchorX", "setAnchorX", "anchorY", "getAnchorY", "setAnchorY", UIProperty.action_type_copy, "load", "", "transFx", "Lcom/meicam/sdk/NvsVideoFx;", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class NvTransformModel {
    private double anchorX;
    private double anchorY;
    private double rotation;
    private double scaleX = 1.0d;
    private double scaleY = 1.0d;
    private double transformX;
    private double transformY;

    public NvTransformModel copy() {
        NvTransformModel nvTransformModel = new NvTransformModel();
        nvTransformModel.transformX = this.transformX;
        nvTransformModel.transformY = this.transformY;
        nvTransformModel.scaleX = this.scaleX;
        nvTransformModel.scaleY = this.scaleY;
        nvTransformModel.rotation = this.rotation;
        nvTransformModel.anchorX = this.anchorX;
        nvTransformModel.anchorY = this.anchorY;
        return nvTransformModel;
    }

    public final double getAnchorX() {
        return this.anchorX;
    }

    public final double getAnchorY() {
        return this.anchorY;
    }

    public final double getRotation() {
        return this.rotation;
    }

    public final double getScaleX() {
        return this.scaleX;
    }

    public final double getScaleY() {
        return this.scaleY;
    }

    public final double getTransformX() {
        return this.transformX;
    }

    public final double getTransformY() {
        return this.transformY;
    }

    public final void load(NvsVideoFx transFx) {
        Intrinsics.checkNotNullParameter(transFx, "transFx");
        this.transformX = transFx.getFloatVal("Trans X");
        this.transformY = transFx.getFloatVal("Trans Y");
        this.scaleX = transFx.getFloatVal("Scale X");
        this.scaleY = transFx.getFloatVal("Scale Y");
        this.rotation = transFx.getFloatVal("Rotation");
    }

    public final void setAnchorX(double d) {
        this.anchorX = d;
    }

    public final void setAnchorY(double d) {
        this.anchorY = d;
    }

    public final void setRotation(double d) {
        this.rotation = d;
    }

    public final void setScaleX(double d) {
        this.scaleX = d;
    }

    public final void setScaleY(double d) {
        this.scaleY = d;
    }

    public final void setTransformX(double d) {
        this.transformX = d;
    }

    public final void setTransformY(double d) {
        this.transformY = d;
    }
}
