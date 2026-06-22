ACCION Mundial ES
Ambiente
ss,sj,se: secuencia de caracter
vj,ve: caracter
g,a: entero //vamos a usarlos para guardar la cantidad de goles y asistencias
Funcion Convertir_num (n:caracter):entero ES
    segun n hacer
        "0" ; Convertir_num:=0
        "1" ; Convertir_num:=1
        "2" ; Convertir_num:=2
        "3" ; Convertir_num:=3
        "4" ; Convertir_num:=4
        "5" ; Convertir_num:=5
        "6" ; Convertir_num:=6
        "7" ; Convertir_num:=7
        "8" ; Convertir_num:=8
        "9" ; Convertir_num:=9
    Fin_segun
Fin_Funcion

Procedimiento SaltarConfe ES
            Mientras vj <> "-" hacer
                avz(sj,vj)
            Fin_Mientras
            avz(sj,vj)
Fin_Procedimiento

Procedimiento GrabarEquipo ES
            Mientras vj <> "-" hacer
                Grabar(ss,vj)
                avz(sj,vj)
            Fin_Mientras
Fin_Procedimiento

Proceso
Arr(sj)
Arr(se)
Crear(ss)
Avz(sj,vj)
Avz(se,ve)

Mientras NDFS(sj) and NFDS (se) hacer
    Mientras vj <> "$" and NFDS(sj) hacer //descubrir conferación
    SaltarConfe()
    i:=1
        Mientras vj <> "%" hacer //separar equipos dentro de cada confederación
            Si i:=1 entonces
                Grabar(ss,%)
                GrabarEquipo()
                Grabar(ss,/)
                Avz(sj,vj)
            Fin_Si
            Mientras vj <> "#"hacer
                //goles
                g:=Convertir_num(ve) * 10
                Avz(se,ve)
                g:=g+Convertir_num(ve)
                Avz(se,ve)
                //asistencias
                a:=Convertir_num(ve) * 10
                Avz(se,ve)
                a:=a+Convertir_num(ve)
                Mientras ve <> # hacer
                    Avz(se,ve)
                Fin_Mientras
                Avz(se,ve)
                Si g > 0 and a > 0 entonces
                    Mientras vj <> "*" hacer
                        Grabar(ss,vj)
                        Avz(sj,vj)
                    Fin_Mientras
                    Grabar(ss,"-")
                Sino
                    Mientras vj <> "*" hacer
                        Avz(sj,vj)
                    Fin_Mientras 
                Fin_Si
                Para k :=1 hasta 5 hacer
                    Avz(sj,vj)
                Fin_Para
            Fin_Mientras
            Avz(sj,vj)
            Si vj <> "%" entonces
                i:=i+1
            Fin_Si
        Fin_Mientras
    Avz(sj,vj) 
    Fin_Mientras
    Si vj = "$" entonces
        Avz(sj,vj)
    Fin_Si
Fin_Mientras 

