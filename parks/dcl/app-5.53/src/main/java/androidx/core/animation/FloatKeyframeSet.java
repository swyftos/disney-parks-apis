package androidx.core.animation;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
class FloatKeyframeSet extends KeyframeSet<Float> implements Keyframes.FloatKeyframes {
    FloatKeyframeSet(Keyframe.FloatKeyframe... floatKeyframeArr) {
        super(floatKeyframeArr);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.core.animation.Keyframes
    public Float getValue(float f) {
        return Float.valueOf(getFloatValue(f));
    }

    @Override // androidx.core.animation.Keyframes
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public FloatKeyframeSet m2877clone() {
        List<Keyframe<T>> list = this.mKeyframes;
        int size = list.size();
        Keyframe.FloatKeyframe[] floatKeyframeArr = new Keyframe.FloatKeyframe[size];
        for (int i = 0; i < size; i++) {
            floatKeyframeArr[i] = (Keyframe.FloatKeyframe) ((Keyframe) list.get(i)).mo2878clone();
        }
        return new FloatKeyframeSet(floatKeyframeArr);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.core.animation.Keyframes.FloatKeyframes
    public float getFloatValue(float f) {
        float floatValue;
        float floatValue2;
        float f2;
        if (f <= 0.0f) {
            Keyframe.FloatKeyframe floatKeyframe = (Keyframe.FloatKeyframe) this.mKeyframes.get(0);
            Keyframe.FloatKeyframe floatKeyframe2 = (Keyframe.FloatKeyframe) this.mKeyframes.get(1);
            floatValue = floatKeyframe.getFloatValue();
            floatValue2 = floatKeyframe2.getFloatValue();
            float fraction = floatKeyframe.getFraction();
            float fraction2 = floatKeyframe2.getFraction();
            Interpolator interpolator = floatKeyframe2.getInterpolator();
            if (interpolator != null) {
                f = interpolator.getInterpolation(f);
            }
            f2 = (f - fraction) / (fraction2 - fraction);
            TypeEvaluator<T> typeEvaluator = this.mEvaluator;
            if (typeEvaluator != 0) {
                return ((Float) typeEvaluator.evaluate(f2, Float.valueOf(floatValue), Float.valueOf(floatValue2))).floatValue();
            }
        } else if (f >= 1.0f) {
            Keyframe.FloatKeyframe floatKeyframe3 = (Keyframe.FloatKeyframe) this.mKeyframes.get(this.mNumKeyframes - 2);
            Keyframe.FloatKeyframe floatKeyframe4 = (Keyframe.FloatKeyframe) this.mKeyframes.get(this.mNumKeyframes - 1);
            floatValue = floatKeyframe3.getFloatValue();
            floatValue2 = floatKeyframe4.getFloatValue();
            float fraction3 = floatKeyframe3.getFraction();
            float fraction4 = floatKeyframe4.getFraction();
            Interpolator interpolator2 = floatKeyframe4.getInterpolator();
            if (interpolator2 != null) {
                f = interpolator2.getInterpolation(f);
            }
            f2 = (f - fraction3) / (fraction4 - fraction3);
            TypeEvaluator<T> typeEvaluator2 = this.mEvaluator;
            if (typeEvaluator2 != 0) {
                return ((Float) typeEvaluator2.evaluate(f2, Float.valueOf(floatValue), Float.valueOf(floatValue2))).floatValue();
            }
        } else {
            Keyframe.FloatKeyframe floatKeyframe5 = (Keyframe.FloatKeyframe) this.mKeyframes.get(0);
            int i = 1;
            while (true) {
                int i2 = this.mNumKeyframes;
                if (i < i2) {
                    Keyframe.FloatKeyframe floatKeyframe6 = (Keyframe.FloatKeyframe) this.mKeyframes.get(i);
                    if (f < floatKeyframe6.getFraction()) {
                        Interpolator interpolator3 = floatKeyframe6.getInterpolator();
                        float fraction5 = (f - floatKeyframe5.getFraction()) / (floatKeyframe6.getFraction() - floatKeyframe5.getFraction());
                        float floatValue3 = floatKeyframe5.getFloatValue();
                        float floatValue4 = floatKeyframe6.getFloatValue();
                        if (interpolator3 != null) {
                            fraction5 = interpolator3.getInterpolation(fraction5);
                        }
                        TypeEvaluator<T> typeEvaluator3 = this.mEvaluator;
                        return typeEvaluator3 == 0 ? floatValue3 + (fraction5 * (floatValue4 - floatValue3)) : ((Float) typeEvaluator3.evaluate(fraction5, Float.valueOf(floatValue3), Float.valueOf(floatValue4))).floatValue();
                    }
                    i++;
                    floatKeyframe5 = floatKeyframe6;
                } else {
                    return ((Float) ((Keyframe) this.mKeyframes.get(i2 - 1)).getValue()).floatValue();
                }
            }
        }
        return floatValue + (f2 * (floatValue2 - floatValue));
    }
}
