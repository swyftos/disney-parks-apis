package androidx.core.animation;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
interface Keyframes<T> extends Cloneable {

    public interface FloatKeyframes extends Keyframes<Float> {
        float getFloatValue(float f);
    }

    Keyframes clone();

    List<Keyframe<T>> getKeyframes();

    T getValue(float f);

    void setEvaluator(TypeEvaluator<T> typeEvaluator);
}
