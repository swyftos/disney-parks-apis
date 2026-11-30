package androidx.core.animation;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
interface Keyframes<T> extends Cloneable {

    public interface FloatKeyframes extends Keyframes<Float> {
        float getFloatValue(float f);
    }

    Keyframes clone();

    List<Keyframe<T>> getKeyframes();

    T getValue(float f);

    void setEvaluator(TypeEvaluator<T> typeEvaluator);
}
