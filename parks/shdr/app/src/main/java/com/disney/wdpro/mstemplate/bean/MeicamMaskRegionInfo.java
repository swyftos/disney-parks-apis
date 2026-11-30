package com.disney.wdpro.mstemplate.bean;

import com.disney.wdpro.mstemplate.adapter.TimelineDataParserAdapter;
import com.disney.wdpro.mstemplate.engine.util.DeepCopyUtil;
import com.meicam.sdk.NvsMaskRegionInfo;
import com.meicam.sdk.NvsPosition2D;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MeicamMaskRegionInfo implements Serializable, TimelineDataParserAdapter {
    private List<RegionInfo> regionInfoArray = new ArrayList();

    public static class Ellipse2D implements Serializable, TimelineDataParserAdapter {
        private MeicamPosition2D center = new MeicamPosition2D(0.0f, 0.0f);
        private float theta = 0.0f;
        private float b = 0.0f;
        private float a = 0.0f;

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public Ellipse2D m2384clone() {
            return (Ellipse2D) DeepCopyUtil.deepClone(this);
        }

        public float getA() {
            return this.a;
        }

        public float getB() {
            return this.b;
        }

        public MeicamPosition2D getCenter() {
            return this.center;
        }

        public float getTheta() {
            return this.theta;
        }

        public void setA(float f) {
            this.a = f;
        }

        public void setB(float f) {
            this.b = f;
        }

        public void setCenter(MeicamPosition2D meicamPosition2D) {
            this.center = meicamPosition2D;
        }

        public void setTheta(float f) {
            this.theta = f;
        }
    }

    public static class Mirror implements Serializable, TimelineDataParserAdapter {
        private MeicamPosition2D center = new MeicamPosition2D(0.0f, 0.0f);
        private float distance;
        private float theta;

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public Mirror m2385clone() {
            return (Mirror) DeepCopyUtil.deepClone(this);
        }

        public MeicamPosition2D getCenter() {
            return this.center;
        }

        public float getDistance() {
            return this.distance;
        }

        public float getTheta() {
            return this.theta;
        }

        public void setCenter(MeicamPosition2D meicamPosition2D) {
            this.center = meicamPosition2D;
        }

        public void setDistance(float f) {
            this.distance = f;
        }

        public void setTheta(float f) {
            this.theta = f;
        }
    }

    public static class RegionInfo implements Serializable, TimelineDataParserAdapter {
        private int type;
        private List<MeicamPosition2D> points = new ArrayList();
        private Mirror mirror = new Mirror();
        private Ellipse2D ellipse2d = new Ellipse2D();
        private Transform2D transform2d = new Transform2D();

        public RegionInfo(int i) {
            this.type = i;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public RegionInfo m2386clone() {
            return (RegionInfo) DeepCopyUtil.deepClone(this);
        }

        public Ellipse2D getEllipse2D() {
            return this.ellipse2d;
        }

        public Mirror getMirror() {
            return this.mirror;
        }

        public List getPoints() {
            return this.points;
        }

        public Transform2D getTransform2D() {
            return this.transform2d;
        }

        public int getType() {
            return this.type;
        }
    }

    public static class Transform2D implements Serializable, TimelineDataParserAdapter {
        private MeicamPosition2D anchor = new MeicamPosition2D(0.0f, 0.0f);
        private MeicamPosition2D scale = new MeicamPosition2D(1.0f, 1.0f);
        private float rotation = 0.0f;
        private MeicamPosition2D translation = new MeicamPosition2D(0.0f, 0.0f);

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public Transform2D m2387clone() {
            return (Transform2D) DeepCopyUtil.deepClone(this);
        }

        public MeicamPosition2D getAnchor() {
            return this.anchor;
        }

        public float getRotation() {
            return this.rotation;
        }

        public MeicamPosition2D getScale() {
            return this.scale;
        }

        public MeicamPosition2D getTranslation() {
            return this.translation;
        }

        public void setAnchor(MeicamPosition2D meicamPosition2D) {
            this.anchor = meicamPosition2D;
        }

        public void setRotation(float f) {
            this.rotation = f;
        }

        public void setScale(MeicamPosition2D meicamPosition2D) {
            this.scale = meicamPosition2D;
        }

        public void setTranslation(MeicamPosition2D meicamPosition2D) {
            this.translation = meicamPosition2D;
        }
    }

    private void setRegionInfoList(NvsMaskRegionInfo nvsMaskRegionInfo) {
        Mirror mirror;
        for (RegionInfo regionInfo : this.regionInfoArray) {
            NvsMaskRegionInfo.RegionInfo regionInfo2 = new NvsMaskRegionInfo.RegionInfo(regionInfo.getType());
            List<NvsPosition2D> points = regionInfo2.getPoints();
            if (points.size() != 0) {
                points.clear();
            }
            for (MeicamPosition2D meicamPosition2D : regionInfo.getPoints()) {
                points.add(new NvsPosition2D(meicamPosition2D.x, meicamPosition2D.y));
            }
            NvsMaskRegionInfo.Ellipse2D ellipse2D = regionInfo2.getEllipse2D();
            Ellipse2D ellipse2D2 = regionInfo.getEllipse2D();
            ellipse2D.setA(ellipse2D2.getA());
            ellipse2D.setB(ellipse2D2.getB());
            ellipse2D.setTheta(ellipse2D2.getTheta());
            ellipse2D.setCenter(new NvsPosition2D(ellipse2D2.getCenter().x, ellipse2D2.getCenter().y));
            NvsMaskRegionInfo.Transform2D transform2D = regionInfo2.getTransform2D();
            Transform2D transform2D2 = regionInfo.getTransform2D();
            transform2D.setAnchor(new NvsPosition2D(transform2D2.getAnchor().x, transform2D2.getAnchor().y));
            transform2D.setRotation(transform2D2.getRotation());
            transform2D.setScale(new NvsPosition2D(transform2D2.getScale().x, transform2D2.getScale().y));
            transform2D.setTranslation(new NvsPosition2D(transform2D2.getTranslation().x, transform2D2.getTranslation().y));
            NvsMaskRegionInfo.Mirror mirror2 = regionInfo2.getMirror();
            if (mirror2 != null && (mirror = regionInfo.getMirror()) != null) {
                mirror2.setTheta(mirror.getTheta());
                mirror2.setDistance(mirror.getDistance());
                MeicamPosition2D center = mirror.getCenter();
                if (center != null) {
                    mirror2.setCenter(new NvsPosition2D(center.x, center.y));
                }
            }
            nvsMaskRegionInfo.addRegionInfo(regionInfo2);
        }
    }

    public void addRegionInfo(RegionInfo regionInfo) {
        this.regionInfoArray.add(regionInfo);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public MeicamMaskRegionInfo m2383clone() {
        return (MeicamMaskRegionInfo) DeepCopyUtil.deepClone(this);
    }

    public NvsMaskRegionInfo getMaskRegionInfo() {
        NvsMaskRegionInfo nvsMaskRegionInfo = new NvsMaskRegionInfo();
        List<RegionInfo> list = this.regionInfoArray;
        if (list != null && list.size() > 0) {
            setRegionInfoList(nvsMaskRegionInfo);
        }
        return nvsMaskRegionInfo;
    }

    public void setRegionInfo(NvsMaskRegionInfo nvsMaskRegionInfo) {
        List<NvsMaskRegionInfo.RegionInfo> regionInfoArray;
        if (nvsMaskRegionInfo == null || (regionInfoArray = nvsMaskRegionInfo.getRegionInfoArray()) == null) {
            return;
        }
        for (NvsMaskRegionInfo.RegionInfo regionInfo : regionInfoArray) {
            RegionInfo regionInfo2 = new RegionInfo(regionInfo.getType());
            List points = regionInfo2.getPoints();
            if (points.size() != 0) {
                points.clear();
            }
            for (NvsPosition2D nvsPosition2D : regionInfo.getPoints()) {
                points.add(new MeicamPosition2D(nvsPosition2D.x, nvsPosition2D.y));
            }
            NvsMaskRegionInfo.Ellipse2D ellipse2D = regionInfo.getEllipse2D();
            Ellipse2D ellipse2D2 = regionInfo2.getEllipse2D();
            ellipse2D2.setA(ellipse2D.getA());
            ellipse2D2.setB(ellipse2D.getB());
            ellipse2D2.setTheta(ellipse2D.getTheta());
            ellipse2D2.setCenter(new MeicamPosition2D(ellipse2D.getCenter().x, ellipse2D.getCenter().y));
            NvsMaskRegionInfo.Transform2D transform2D = regionInfo.getTransform2D();
            Transform2D transform2D2 = regionInfo2.getTransform2D();
            transform2D2.setAnchor(new MeicamPosition2D(transform2D.getAnchor().x, transform2D.getAnchor().y));
            transform2D2.setRotation(transform2D.getRotation());
            transform2D2.setScale(new MeicamPosition2D(transform2D.getScale().x, transform2D.getScale().y));
            transform2D2.setTranslation(new MeicamPosition2D(transform2D.getTranslation().x, transform2D.getTranslation().y));
            NvsMaskRegionInfo.Mirror mirror = new NvsMaskRegionInfo.Mirror();
            Mirror mirror2 = regionInfo2.getMirror();
            if (mirror2 != null) {
                mirror2.setTheta(mirror.getTheta());
                mirror2.setDistance(mirror.getDistance());
                if (mirror.getCenter() != null) {
                    mirror2.setCenter(new MeicamPosition2D(mirror.getCenter().x, mirror.getCenter().y));
                }
            }
            addRegionInfo(regionInfo2);
        }
    }
}
