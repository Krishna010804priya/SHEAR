package com.shear.config;

import soot.*;
import soot.options.Options;

import java.util.Collections;

public class SootConfig {

    public static void initialize(String jarPath) {

        G.reset();

        Options.v().set_prepend_classpath(true);
        Options.v().set_whole_program(true);
        Options.v().set_allow_phantom_refs(true);

        Options.v().set_process_dir(Collections.singletonList(jarPath));
        Options.v().set_src_prec(Options.src_prec_only_class);
        Options.v().set_output_format(Options.output_format_none);

        // Enable Spark call graph
        Options.v().setPhaseOption("cg.spark", "on");

        Scene.v().loadNecessaryClasses();
    }
}
