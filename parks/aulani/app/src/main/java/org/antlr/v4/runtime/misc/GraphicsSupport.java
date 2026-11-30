package org.antlr.v4.runtime.misc;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import javax.imageio.ImageIO;
import javax.print.DocFlavor;
import javax.print.PrintException;
import javax.print.SimpleDoc;
import javax.print.StreamPrintServiceFactory;
import javax.print.attribute.DocAttributeSet;
import javax.print.attribute.HashPrintRequestAttributeSet;
import javax.swing.JComponent;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class GraphicsSupport {
    public static void saveImage(final JComponent jComponent, String str) throws IOException, PrintException {
        if (str.endsWith(".ps") || str.endsWith(".eps")) {
            DocFlavor.SERVICE_FORMATTED service_formatted = DocFlavor.SERVICE_FORMATTED.PRINTABLE;
            StreamPrintServiceFactory[] streamPrintServiceFactoryArrLookupStreamPrintServiceFactories = StreamPrintServiceFactory.lookupStreamPrintServiceFactories(service_formatted, "application/postscript");
            System.out.println(Arrays.toString(streamPrintServiceFactoryArrLookupStreamPrintServiceFactories));
            if (streamPrintServiceFactoryArrLookupStreamPrintServiceFactories.length > 0) {
                FileOutputStream fileOutputStream = new FileOutputStream(str);
                streamPrintServiceFactoryArrLookupStreamPrintServiceFactories[0].getPrintService(fileOutputStream).createPrintJob().print(new SimpleDoc(new Printable() { // from class: org.antlr.v4.runtime.misc.GraphicsSupport.1
                    public int print(Graphics graphics, PageFormat pageFormat, int i) {
                        if (i >= 1) {
                            return 1;
                        }
                        Graphics2D graphics2D = (Graphics2D) graphics;
                        graphics2D.translate((pageFormat.getWidth() - pageFormat.getImageableWidth()) / 2.0d, (pageFormat.getHeight() - pageFormat.getImageableHeight()) / 2.0d);
                        if (jComponent.getWidth() > pageFormat.getImageableWidth() || jComponent.getHeight() > pageFormat.getImageableHeight()) {
                            double dMin = Math.min(pageFormat.getImageableWidth() / ((double) (jComponent.getWidth() + 1)), pageFormat.getImageableHeight() / ((double) (jComponent.getHeight() + 1)));
                            graphics2D.scale(dMin, dMin);
                        }
                        jComponent.paint(graphics);
                        return 0;
                    }
                }, service_formatted, (DocAttributeSet) null), new HashPrintRequestAttributeSet());
                fileOutputStream.close();
                return;
            }
            return;
        }
        Rectangle bounds = jComponent.getBounds();
        BufferedImage bufferedImage = new BufferedImage(bounds.width, bounds.height, 1);
        Graphics2D graphics = bufferedImage.getGraphics();
        graphics.setColor(Color.WHITE);
        graphics.fill(bounds);
        jComponent.paint(graphics);
        String strSubstring = str.substring(str.lastIndexOf(46) + 1);
        if (!ImageIO.write(bufferedImage, strSubstring, new File(str))) {
            System.err.println("Now imager for " + strSubstring);
        }
        graphics.dispose();
    }
}
