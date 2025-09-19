-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema lab4_paucar
-- -----------------------------------------------------

-- -----------------------------------------------------
-- Schema lab4_paucar
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `lab4_paucar` DEFAULT CHARACTER SET utf8 ;
USE `lab4_paucar` ;

-- -----------------------------------------------------
-- Table `lab4_paucar`.`tablero`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `lab4_paucar`.`tablero` (
  `idtablero` INT NOT NULL,
  PRIMARY KEY (`idtablero`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `lab4_paucar`.`casilla`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `lab4_paucar`.`casilla` (
  `idcasilla` INT NOT NULL AUTO_INCREMENT,
  `color` VARCHAR(45) NOT NULL,
  `oculto` TINYINT(1) NULL,
  `tablero_idtablero` INT NOT NULL,
  `coordenada` VARCHAR(45) NOT NULL,
  `entidad` ENUM('I', 'F', 'O', 'A', 'S', 'C', 'P') NULL DEFAULT 'O',
  PRIMARY KEY (`idcasilla`),
  INDEX `fk_casilla_tablero_idx` (`tablero_idtablero` ASC) VISIBLE,
  CONSTRAINT `fk_casilla_tablero`
    FOREIGN KEY (`tablero_idtablero`)
    REFERENCES `lab4_paucar`.`tablero` (`idtablero`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
